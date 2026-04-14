package com.example.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CustomerDAO;
import model.Customer;

@WebServlet("/khach-hang/add")
public class CustomerCreateServlet extends HttpServlet {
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
                    "Ban khong co quyen them khach hang.");
            return;
        }

        prepareForm(request);
        request.getRequestDispatcher("/WEB-INF/admin/customerCreate.jsp").forward(request, response);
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
                    "Ban khong co quyen them khach hang.");
            return;
        }

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String maKhachHang = trim(request.getParameter("maKhachHang"));
        String tenKhachHang = trim(request.getParameter("tenKhachHang"));
        String sdt = trim(request.getParameter("sdt"));
        String email = trim(request.getParameter("email"));
        String maLoaiKhachHang = trim(request.getParameter("maLoaiKhachHang"));
        String matKhau = request.getParameter("matKhau");
        String xacNhanMatKhau = request.getParameter("xacNhanMatKhau");

        String validationError = validateCustomer(maKhachHang, tenKhachHang, sdt, email, maLoaiKhachHang, matKhau, xacNhanMatKhau);
        if (validationError != null) {
            request.setAttribute("errorMessage", validationError);
            request.setAttribute("formCustomerId", maKhachHang);
            request.setAttribute("formTenKhachHang", tenKhachHang);
            request.setAttribute("formSdt", sdt);
            request.setAttribute("formEmail", email);
            request.setAttribute("formMaLoaiKhachHang", maLoaiKhachHang);
            request.setAttribute("customerTypes", CustomerDAO.getCustomerTypes());
            request.getRequestDispatcher("/WEB-INF/admin/customerCreate.jsp").forward(request, response);
            return;
        }

        Customer customer = new Customer();
        customer.setMaKhachHang(maKhachHang);
        customer.setTenKhachHang(tenKhachHang);
        customer.setSdt(sdt);
        customer.setEmail(email);
        customer.setMatKhau(matKhau.trim());
        customer.setSoGioChoi(0);
        customer.setSoDu(0);
        customer.setMaLoaiKhachHang(maLoaiKhachHang);

        try {
            CustomerDAO.insertCustomer(customer);
            response.sendRedirect(request.getContextPath() + "/khach-hang?added=1");
        } catch (RuntimeException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("formCustomerId", maKhachHang);
            request.setAttribute("formTenKhachHang", tenKhachHang);
            request.setAttribute("formSdt", sdt);
            request.setAttribute("formEmail", email);
            request.setAttribute("formMaLoaiKhachHang", maLoaiKhachHang);
            request.setAttribute("customerTypes", CustomerDAO.getCustomerTypes());
            request.getRequestDispatcher("/WEB-INF/admin/customerCreate.jsp").forward(request, response);
        }
    }

    private void prepareForm(HttpServletRequest request) {
        request.setAttribute("customerTypes", CustomerDAO.getCustomerTypes());
        request.setAttribute("formCustomerId", CustomerDAO.generateNextCustomerId());
        request.setAttribute("formMaLoaiKhachHang", "");
        request.setAttribute("formTenKhachHang", "");
        request.setAttribute("formSdt", "");
        request.setAttribute("formEmail", "");
    }

    private String validateCustomer(String maKhachHang, String tenKhachHang, String sdt, String email,
            String maLoaiKhachHang, String matKhau, String xacNhanMatKhau) {
        if (maKhachHang.isEmpty()) {
            return "Vui long nhap ma khach hang.";
        }
        if (!maKhachHang.matches("KH\\d{4}")) {
            return "Ma khach hang phai co dang KH0001.";
        }
        if (CustomerDAO.customerExists(maKhachHang)) {
            return "Ma khach hang da ton tai.";
        }
        if (tenKhachHang.isEmpty()) {
            return "Vui long nhap ten khach hang.";
        }
        if (!sdt.matches("\\d{10}")) {
            return "So dien thoai phai gom dung 10 chu so.";
        }
        if (CustomerDAO.phoneExists(sdt, null)) {
            return "So dien thoai da ton tai.";
        }
        if (email.isEmpty()) {
            return "Vui long nhap email.";
        }
        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            return "Email khong hop le.";
        }
        if (CustomerDAO.emailExists(email, null)) {
            return "Email da ton tai.";
        }
        if (maLoaiKhachHang.isEmpty()) {
            return "Vui long chon loai khach hang.";
        }
        if (matKhau == null || matKhau.trim().isEmpty()) {
            return "Vui long nhap mat khau khoi tao.";
        }
        if (!matKhau.equals(xacNhanMatKhau)) {
            return "Mat khau xac nhan khong khop.";
        }
        if (matKhau.trim().length() < 6) {
            return "Mat khau phai co it nhat 6 ky tu.";
        }
        return null;
    }

    private String trim(String value) {
        return value == null ? "" : value.trim();
    }
}