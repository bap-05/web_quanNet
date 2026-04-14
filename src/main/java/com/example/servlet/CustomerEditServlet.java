package com.example.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CustomerDAO;
import model.Customer;
import model.CustomerType;

@WebServlet("/khach-hang/edit")
public class CustomerEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/dangnhap.jsp");
            return;
        }

        if (!Boolean.TRUE.equals(session.getAttribute("canManageCustomers"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Ban khong co quyen cap nhat khach hang.");
            return;
        }

        String maKhachHang = request.getParameter("maKhachHang");
        if (maKhachHang == null || maKhachHang.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Thieu ma khach hang.");
            return;
        }

        Customer customer = CustomerDAO.getCustomerById(maKhachHang.trim());
        if (customer == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Khong tim thay khach hang.");
            return;
        }

        List<CustomerType> customerTypes = CustomerDAO.getCustomerTypes();
        request.setAttribute("customer", customer);
        request.setAttribute("customerTypes", customerTypes);
        request.setAttribute("keyword", safeKeyword(request.getParameter("keyword")));
        request.getRequestDispatcher("/WEB-INF/admin/customerEdit.jsp").forward(request, response);
    }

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
                    "Ban khong co quyen cap nhat khach hang.");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String maKhachHang = trim(request.getParameter("maKhachHang"));
        String tenKhachHang = trim(request.getParameter("tenKhachHang"));
        String sdt = trim(request.getParameter("sdt"));
        String email = trim(request.getParameter("email"));
        String maLoaiKhachHang = trim(request.getParameter("maLoaiKhachHang"));
        String matKhauMoi = request.getParameter("matKhauMoi");
        String xacNhanMatKhau = request.getParameter("xacNhanMatKhau");
        String keyword = safeKeyword(request.getParameter("keyword"));

        Customer existingCustomer = CustomerDAO.getCustomerById(maKhachHang);
        if (existingCustomer == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Khong tim thay khach hang.");
            return;
        }

        String validationError = validateCustomer(tenKhachHang, sdt, email, maLoaiKhachHang, matKhauMoi, xacNhanMatKhau);
        if (validationError != null) {
            request.setAttribute("errorMessage", validationError);
            request.setAttribute("customer", existingCustomer);
            request.setAttribute("customerTypes", CustomerDAO.getCustomerTypes());
            request.setAttribute("keyword", keyword);
            request.getRequestDispatcher("/WEB-INF/admin/customerEdit.jsp").forward(request, response);
            return;
        }

        Customer customer = new Customer();
        customer.setMaKhachHang(maKhachHang);
        customer.setTenKhachHang(tenKhachHang);
        customer.setSdt(sdt);
        customer.setEmail(email);
        customer.setMaLoaiKhachHang(maLoaiKhachHang);
        customer.setMatKhau(matKhauMoi == null ? "" : matKhauMoi.trim());

        try {
            CustomerDAO.updateCustomer(customer);
            response.sendRedirect(request.getContextPath() + "/khach-hang?keyword=" + urlEncode(keyword) + "&updated=1");
        } catch (RuntimeException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("customer", existingCustomer);
            request.setAttribute("customerTypes", CustomerDAO.getCustomerTypes());
            request.setAttribute("keyword", keyword);
            request.getRequestDispatcher("/WEB-INF/admin/customerEdit.jsp").forward(request, response);
        }
    }

    private String validateCustomer(String tenKhachHang, String sdt, String email, String maLoaiKhachHang,
            String matKhauMoi, String xacNhanMatKhau) {
        if (tenKhachHang.isEmpty()) {
            return "Vui long nhap ten khach hang.";
        }
        if (sdt.isEmpty()) {
            return "Vui long nhap so dien thoai.";
        }
        if (!sdt.matches("\\d{10}")) {
            return "So dien thoai phai gom dung 10 chu so.";
        }
        if (email.isEmpty()) {
            return "Vui long nhap email.";
        }
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return "Email khong hop le.";
        }
        if (maLoaiKhachHang.isEmpty()) {
            return "Vui long chon loai khach hang.";
        }

        boolean hasNewPassword = matKhauMoi != null && !matKhauMoi.trim().isEmpty();
        boolean hasConfirmPassword = xacNhanMatKhau != null && !xacNhanMatKhau.trim().isEmpty();
        if (hasNewPassword || hasConfirmPassword) {
            if (!hasNewPassword || !hasConfirmPassword) {
                return "Vui long nhap day du mat khau moi va xac nhan mat khau.";
            }
            if (!matKhauMoi.equals(xacNhanMatKhau)) {
                return "Mat khau xac nhan khong khop.";
            }
        }

        return null;
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private String safeKeyword(String keyword) {
        return keyword == null ? "" : keyword.trim();
    }

    private String urlEncode(String value) throws IOException {
        try {
            return java.net.URLEncoder.encode(value == null ? "" : value, "UTF-8");
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IOException("Khong the ma hoa tham so tim kiem", e);
        }
    }
}