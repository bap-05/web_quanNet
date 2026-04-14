package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.CartItem;
import util.DBConnect;

@WebServlet("/thanhtoan")
public class ThanhToanServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        
        // Kiểm tra đăng nhập
        String sdt = (String) session.getAttribute("username");
        if (sdt == null) {
            session.setAttribute("errorMessage", "Vui lòng đăng nhập để thanh toán!");
            response.sendRedirect("dangnhap.jsp");
            return;
        }

        System.out.println("SDT from session: " + sdt); // Debug log
        
        // Lấy giỏ hàng từ session
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
        
        if (cart == null || cart.isEmpty()) {
            session.setAttribute("errorMessage", "Giỏ hàng trống!");
            response.sendRedirect("giohang.jsp");
            return;
        }

        Connection conn = null;
        CallableStatement cstmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String finalMaHoaDon = null;
        double tongTien = 0;
        
        try {
            conn = DBConnect.getConnection();
            conn.setAutoCommit(false); // Bắt đầu transaction
            
            // Lấy mã khách hàng từ số điện thoại
            String maKhachHang = null;
            String tenKhachHang = null;
            pstmt = conn.prepareStatement("SELECT maKhachHang, tenKhachHang FROM KhachHang WHERE sdt = ?");
            pstmt.setString(1, sdt);
            System.out.println("Executing SQL with SDT: " + sdt); // Debug log
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                maKhachHang = rs.getString("maKhachHang");
                tenKhachHang = rs.getString("tenKhachHang");
                System.out.println("Found maKhachHang: " + maKhachHang + ", tenKhachHang: " + tenKhachHang); // Debug log
            } else {
                throw new Exception("Không tìm thấy thông tin khách hàng! Vui lòng kiểm tra lại đăng nhập.");
            }
            
            // Thêm từng món vào hóa đơn sử dụng stored procedure mới
            for (CartItem item : cart) {
                cstmt = conn.prepareCall("{call sp_ThemMonAnTheoKhachHang(?, ?, ?)}");
                cstmt.setString(1, maKhachHang);
                cstmt.setString(2, item.getId());
                cstmt.setInt(3, item.getQuantity());
                rs = cstmt.executeQuery();
                
                if (!rs.next() || rs.getString(1).startsWith("Error")) {
                    throw new Exception("Lỗi khi thêm món " + item.getName() + " vào giỏ hàng");
                }
                
                String maHoaDon = rs.getString("MaHoaDon");
                if (maHoaDon != null) {
                    finalMaHoaDon = maHoaDon; // Lưu mã hóa đơn cuối cùng
                    
                    // Cập nhật trạng thái hóa đơn thành "Đã đặt"
                    cstmt = conn.prepareCall("{call sp_CapNhatTrangThaiHoaDon(?, ?)}");
                    cstmt.setString(1, maHoaDon);
                    cstmt.setString(2, "Đã đặt");
                    cstmt.execute();
                }
            }
            
            // Lấy tổng tiền của hóa đơn
            if (finalMaHoaDon != null) {
                pstmt = conn.prepareStatement(
                    "SELECT tongTienDoAn FROM HoaDon WHERE maHoaDon = ?"
                );
                pstmt.setString(1, finalMaHoaDon);
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    tongTien = rs.getDouble("tongTienDoAn");
                }
            }
            
            // Commit transaction
            conn.commit();
            
            // Xóa giỏ hàng và thêm thông báo thành công
            session.removeAttribute("cart");
            
            // Tạo thông báo chi tiết
            StringBuilder message = new StringBuilder();
            message.append("Đặt hàng thành công!<br>");
            message.append("Mã đơn hàng: ").append(finalMaHoaDon).append("<br>");
            message.append("Tổng tiền: ").append(String.format("%,.0f", tongTien)).append(" đ<br>");
            message.append("Cảm ơn quý khách đã đặt hàng!");
            
            session.setAttribute("successMessage", message.toString());
            
            // Chuyển về trang giỏ hàng
            response.sendRedirect("giohang.jsp");
            
        } catch (Exception e) {
            // Rollback nếu có lỗi
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            
            e.printStackTrace();
            session.setAttribute("errorMessage", "Có lỗi xảy ra khi xử lý đơn hàng: " + e.getMessage());
            response.sendRedirect("giohang.jsp");
        } finally {
            try {
                if (rs != null) rs.close();
                if (cstmt != null) cstmt.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) {
                    conn.setAutoCommit(true);
                    conn.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
} 