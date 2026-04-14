package com.example.servlet;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.CartItem;

@WebServlet(name = "AddToCartServlet", urlPatterns = {"/addToCart"})
public class AddToCartServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        
        // Kiểm tra đăng nhập
        if (session.getAttribute("username") == null) {
            response.sendRedirect("dangnhap.jsp");
            return;
        }
        
        // Lấy giỏ hàng từ session hoặc tạo mới
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        
        // Lấy thông tin sản phẩm từ form
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String imageUrl = request.getParameter("imageUrl");
        
        // Kiểm tra sản phẩm đã có trong giỏ hàng chưa
        boolean itemExists = false;
        for (CartItem item : cart) {
            if (item.getId().equals(id)) {
                item.setQuantity(item.getQuantity() + 1);
                itemExists = true;
                break;
            }
        }
        
        // Nếu sản phẩm chưa có trong giỏ hàng, thêm mới
        if (!itemExists) {
            cart.add(new CartItem(id, name, price, 1, imageUrl));
        }
        
        // Cập nhật giỏ hàng vào session
        session.setAttribute("cart", cart);
        
        // Thêm thông báo thành công
        session.setAttribute("message", "Đã thêm " + name + " vào giỏ hàng!");
        
        // Chuyển hướng về trang trước đó
        String referer = request.getHeader("Referer");
        response.sendRedirect(referer != null ? referer : "home");
    }
}