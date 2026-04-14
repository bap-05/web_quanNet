package com.example.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CustomerDAO;

@WebServlet("/khach-hang/delete")
public class CustomerDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/dangnhap.jsp");
            return;
        }

        if (!Boolean.TRUE.equals(session.getAttribute("canManageCustomers"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Ban khong co quyen xoa khach hang.");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        String maKhachHang = trim(request.getParameter("maKhachHang"));
        String keyword = trim(request.getParameter("keyword"));

        if (maKhachHang.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thieu ma khach hang.");
            return;
        }

        try {
            CustomerDAO.deleteCustomer(maKhachHang);
            response.sendRedirect(request.getContextPath() + "/khach-hang?keyword=" + urlEncode(keyword) + "&deleted=1");
        } catch (RuntimeException e) {
            response.sendRedirect(request.getContextPath() + "/khach-hang?keyword=" + urlEncode(keyword) + "&deleteError=1");
        }
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private String urlEncode(String value) throws IOException {
        try {
            return java.net.URLEncoder.encode(value == null ? "" : value, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IOException("Khong the ma hoa tham so tim kiem", e);
        }
    }
}