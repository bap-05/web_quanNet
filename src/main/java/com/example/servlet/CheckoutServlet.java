package com.example.servlet;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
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

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        
        // Kiểm tra đăng nhập
        String username = (String) session.getAttribute("username");
        if (username == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }
        
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
        
        if (cart != null && !cart.isEmpty()) {
            Connection conn = null;
            PreparedStatement pstmt = null;
            CallableStatement cstmt = null;
            ResultSet rs = null;
            
            try {
                conn = DBConnect.getConnection();
                conn.setAutoCommit(false); // Bắt đầu transaction
                
                // 1. Tạo hóa đơn mới và lấy mã hóa đơn
                cstmt = conn.prepareCall("{call sp_CreateHoaDon(?, ?)}");
                cstmt.setString(1, username);
                cstmt.setString(2, null); // maNhanVien = null cho đơn web
                rs = cstmt.executeQuery();
                
                String maHoaDon = null;
                if (rs.next()) {
                    maHoaDon = rs.getString("MaHoaDon");
                }
                
                if (maHoaDon == null) {
                    throw new Exception("Không thể tạo hóa đơn mới");
                }
                
                // 2. Thêm từng món vào HoaDonDoAn
                for (CartItem item : cart) {
                    cstmt = conn.prepareCall("{call sp_ThemDoAnVaoGio(?, ?, ?)}");
                    cstmt.setString(1, maHoaDon);
                    cstmt.setString(2, item.getId());
                    cstmt.setInt(3, item.getQuantity());
                    cstmt.execute();
                }
                
                // 3. Gọi sp_DatMonTuWeb để tạo lịch sử sử dụng và liên kết với hóa đơn
                cstmt = conn.prepareCall("{call sp_DatMonTuWeb(?, ?)}");
                cstmt.setString(1, username);
                cstmt.setString(2, maHoaDon);
                rs = cstmt.executeQuery();
                
                if (!rs.next() || !rs.getString("Result").equals("Success")) {
                    throw new Exception("Không thể tạo lịch sử sử dụng");
                }
                
                // 4. Commit transaction
                conn.commit();
                
                // 5. Xóa giỏ hàng và thêm thông báo thành công
                session.removeAttribute("cart");
                session.setAttribute("message", "Đặt hàng thành công!");
                
                // Chuyển hướng về trang chủ
                response.sendRedirect("index.jsp");
                
            } catch (Exception e) {
                try {
                    if (conn != null) {
                        conn.rollback();
                    }
                } catch (Exception rollbackEx) {
                    rollbackEx.printStackTrace();
                }
                
                e.printStackTrace();
                session.setAttribute("error", "Lỗi khi đặt hàng: " + e.getMessage());
                response.sendRedirect("giohang.jsp");
                
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (pstmt != null) pstmt.close();
                    if (cstmt != null) cstmt.close();
                    if (conn != null) {
                        conn.setAutoCommit(true);
                        conn.close();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            session.setAttribute("error", "Giỏ hàng trống!");
            response.sendRedirect("giohang.jsp");
        }
    }
} 