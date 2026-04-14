package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import util.DBConnect;

@WebServlet("/clearCart")
public class ClearCartServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        
        // Kiểm tra đăng nhập
        String sdt = (String) session.getAttribute("username");
        if (sdt == null) {
            session.setAttribute("errorMessage", "Vui lòng đăng nhập!");
            response.sendRedirect("giohang.jsp");
            return;
        }

        Connection conn = null;
        CallableStatement cstmt = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnect.getConnection();
            
            // Lấy mã khách hàng từ số điện thoại
            String maKhachHang = null;
            pstmt = conn.prepareStatement("SELECT maKhachHang FROM KhachHang WHERE sdt = ?");
            pstmt.setString(1, sdt);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                maKhachHang = rs.getString("maKhachHang");
                
                // Gọi stored procedure để xóa giỏ hàng
                cstmt = conn.prepareCall("{call sp_XoaGioHang(?)}");
                cstmt.setString(1, maKhachHang);
                rs = cstmt.executeQuery();
                
                if (rs.next()) {
                    String result = rs.getString("Result");
                    if (result.equals("Success")) {
                        // Xóa giỏ hàng trong session
                        session.removeAttribute("cart");
                        session.setAttribute("successMessage", "Đã xóa toàn bộ giỏ hàng!");
                    } else if (result.equals("No cart found")) {
                        session.removeAttribute("cart");
                        session.setAttribute("successMessage", "Giỏ hàng đã trống!");
                    } else {
                        session.setAttribute("errorMessage", "Có lỗi xảy ra: " + result);
                    }
                }
            } else {
                session.setAttribute("errorMessage", "Không tìm thấy thông tin khách hàng!");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMessage", "Có lỗi xảy ra khi xóa giỏ hàng: " + e.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (cstmt != null) cstmt.close();
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        response.sendRedirect("giohang.jsp");
    }
} 