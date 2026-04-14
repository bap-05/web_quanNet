package com.example.servlet;

import model.CartItem;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/updateCart")
public class CartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
        
        if (cart == null) {
            cart = new ArrayList<>();
        }

        String action = request.getParameter("action");
        String itemId = request.getParameter("itemId");

        if ("add".equals(action)) {
            // Thêm món mới vào giỏ hàng
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            String imageUrl = request.getParameter("imageUrl");
            
            boolean found = false;
            for (CartItem item : cart) {
                if (item.getId().equals(itemId)) {
                    item.setQuantity(item.getQuantity() + 1);
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                cart.add(new CartItem(itemId, name, price, 1, imageUrl));
            }
        } 
        else if ("increase".equals(action)) {
            for (CartItem item : cart) {
                if (item.getId().equals(itemId)) {
                    item.setQuantity(item.getQuantity() + 1);
                    break;
                }
            }
        } 
        else if ("decrease".equals(action)) {
            for (CartItem item : cart) {
                if (item.getId().equals(itemId)) {
                    if (item.getQuantity() > 1) {
                        item.setQuantity(item.getQuantity() - 1);
                    }
                    break;
                }
            }
        } 
        else if ("remove".equals(action)) {
            cart.removeIf(item -> item.getId().equals(itemId));
        }

        session.setAttribute("cart", cart);
        response.sendRedirect(request.getContextPath() + "/giohang.jsp");
    }
} 