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
import javax.servlet.http.HttpSession;

import util.DBConnect;

@WebServlet("/dangnhap")
public class DangNhapServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String phoneNumber = request.getParameter("username");
        String password = request.getParameter("password");

        if (phoneNumber != null) {
            phoneNumber = phoneNumber.trim();
        }
        if (password != null) {
            password = password.trim();
        }

        if (phoneNumber != null && password != null) {
            // Lấy thông tin người dùng từ database
            UserInfo userInfo = getUserInfo(phoneNumber, password);
            
            if (userInfo != null) {
                // Lưu thông tin người dùng vào session
                HttpSession session = request.getSession();
                session.setAttribute("username", phoneNumber); // Lưu số điện thoại vào username
                session.setAttribute("tenKhachHang", userInfo.displayName);
                session.setAttribute("userRole", userInfo.role);
                session.setAttribute("isAdmin", "ADMIN".equals(userInfo.role));
                session.setAttribute("canManageCustomers",
                        "ADMIN".equals(userInfo.role) || "STAFF".equals(userInfo.role));

                if (Boolean.TRUE.equals(session.getAttribute("canManageCustomers"))) {
                    response.sendRedirect(request.getContextPath() + "/khach-hang");
                } else {
                    // Chuyển hướng về trang chủ
                    response.sendRedirect(request.getContextPath() + "/home");
                }
            } else {
                // Nếu đăng nhập thất bại, hiển thị thông báo lỗi
                request.setAttribute("error", "Số điện thoại hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("/dangnhap.jsp").forward(request, response);
            }
        }
    }

    private UserInfo getUserInfo(String phoneNumber, String password) {
        String sql = "SELECT TOP 1 displayName, role FROM ("
                + "SELECT nv.tenNhanVien AS displayName, "
                + "CASE WHEN nv.maLoaiNhanVien = 'LNV001' THEN 'ADMIN' ELSE 'STAFF' END AS role, "
                + "1 AS priority "
                + "FROM NhanVien nv WHERE nv.sdt = ? AND nv.matKhau = ? "
                + "UNION ALL "
                + "SELECT kh.tenKhachHang AS displayName, 'CUSTOMER' AS role, 2 AS priority "
                + "FROM KhachHang kh WHERE kh.sdt = ? AND kh.matKhau = ?"
                + ") u ORDER BY priority";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, phoneNumber);
            stmt.setString(2, password);
            stmt.setString(3, phoneNumber);
            stmt.setString(4, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    UserInfo userInfo = new UserInfo();
                    userInfo.displayName = rs.getString("displayName");
                    userInfo.role = rs.getString("role");
                    return userInfo;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/dangnhap.jsp").forward(request, response);
    }

    // Inner class để lưu thông tin người dùng
    private static class UserInfo {
        String displayName;
        String role;
    }
}