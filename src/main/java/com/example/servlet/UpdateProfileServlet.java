package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import util.DBConnect;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        
        // Kiểm tra đăng nhập
        String sdt = (String) session.getAttribute("username");
        if (sdt == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }
        
        // Lấy thông tin từ form
        String tenKhachHang = request.getParameter("tenKhachHang");
        String email = request.getParameter("email");
        String matKhau = request.getParameter("matKhau");
        String xacNhanMatKhau = request.getParameter("xacNhanMatKhau");
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBConnect.getConnection();
            
            // Nếu có thay đổi mật khẩu
            if (matKhau != null && !matKhau.trim().isEmpty()) {
                if (!matKhau.equals(xacNhanMatKhau)) {
                    session.setAttribute("errorMessage", "Mật khẩu xác nhận không khớp!");
                    response.sendRedirect("editProfile.jsp");
                    return;
                }
                
                // Cập nhật thông tin và mật khẩu
                String sql = "UPDATE KhachHang SET tenKhachHang = ?, email = ?, matKhau = ? WHERE sdt = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, tenKhachHang);
                pstmt.setString(2, email);
                pstmt.setString(3, matKhau);
                pstmt.setString(4, sdt);
            } else {
                // Chỉ cập nhật thông tin, không đổi mật khẩu
                String sql = "UPDATE KhachHang SET tenKhachHang = ?, email = ? WHERE sdt = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, tenKhachHang);
                pstmt.setString(2, email);
                pstmt.setString(3, sdt);
            }
            
            int result = pstmt.executeUpdate();
            
            if (result > 0) {
                session.setAttribute("message", "Cập nhật thông tin thành công!");
            } else {
                session.setAttribute("errorMessage", "Không thể cập nhật thông tin!");
            }
            
            response.sendRedirect("profile.jsp");
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Có lỗi xảy ra: " + e.getMessage());
            response.sendRedirect("editProfile.jsp");
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
} 