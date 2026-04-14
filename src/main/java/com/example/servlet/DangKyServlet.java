package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import util.DBConnect;

@WebServlet("/dangky")
public class DangKyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String phoneNumber = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String customerName = request.getParameter("customerName");

        // Kiểm tra các trường bắt buộc
        if (phoneNumber == null || password == null || customerName == null ||
            phoneNumber.trim().isEmpty() || password.trim().isEmpty() || 
            customerName.trim().isEmpty()) {
            request.setAttribute("error", "Vui lòng điền đầy đủ thông tin!");
            request.getRequestDispatcher("/dangki.jsp").forward(request, response);
            return;
        }

        // Kiểm tra mật khẩu và xác nhận mật khẩu
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu và xác nhận mật khẩu không khớp!");
            request.getRequestDispatcher("/dangki.jsp").forward(request, response);
            return;
        }

        // Kiểm tra số điện thoại đã tồn tại chưa
        if (isUserExists(phoneNumber)) {
            request.setAttribute("error", "Số điện thoại đã được đăng ký!");
            request.getRequestDispatcher("/dangki.jsp").forward(request, response);
            return;
        }

        // Lưu thông tin người dùng vào cơ sở dữ liệu
        try {
            if (saveUser(phoneNumber, password, customerName)) {
                // Chuyển hướng về trang đăng nhập
                response.sendRedirect(request.getContextPath() + "/dangnhap.jsp");
            } else {
                request.setAttribute("error", "Có lỗi xảy ra khi đăng ký!");
                request.getRequestDispatcher("/dangki.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            request.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("/dangki.jsp").forward(request, response);
        }
    }

    private boolean isUserExists(String phoneNumber) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            String sql = "SELECT sdt FROM KhachHang WHERE sdt = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, phoneNumber);
            rs = stmt.executeQuery();
            
            return rs.next();
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private boolean saveUser(String phoneNumber, String password, String customerName) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DBConnect.getConnection();
            String sql = "INSERT INTO KhachHang (maKhachHang, tenKhachHang, sdt, matKhau, soGioChoi, soDu, maLoaiKhachHang) VALUES (?, ?, ?, ?, 0, 0, 'LK0001')";
            stmt = conn.prepareStatement(sql);
            
            // Tạo mã khách hàng mới (KH + số thứ tự)
            String maKhachHang = generateNewCustomerId(conn);
            
            stmt.setString(1, maKhachHang);
            stmt.setString(2, customerName);
            stmt.setString(3, phoneNumber);
            stmt.setString(4, password);
            
            return stmt.executeUpdate() > 0;
            
        } finally {
            try {
                if (stmt != null) stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private String generateNewCustomerId(Connection conn) throws SQLException {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT TOP 1 maKhachHang FROM KhachHang ORDER BY maKhachHang DESC";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                String lastId = rs.getString("maKhachHang");
                // Lấy phần số từ mã khách hàng (bỏ qua 2 ký tự đầu 'KH')
                String numberStr = lastId.substring(2);
                // Chuyển chuỗi số thành số nguyên
                int number = Integer.parseInt(numberStr);
                number++; // Tăng số lên 1
                // Format số thành chuỗi với độ dài 4 ký tự, thêm số 0 vào trước nếu cần
                return String.format("KH%04d", number);
            }
            return "KH0001"; // Mã đầu tiên nếu chưa có khách hàng nào
            
        } catch (NumberFormatException e) {
            // Xử lý trường hợp không thể parse số
            e.printStackTrace();
            return "KH0001";
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/dangki.jsp").forward(request, response);
    }
}