<%@page import="model.CartItem"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.sql.*"%>
<%@page import="util.DBConnect"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%-- <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/header.css"> --%>
<header class="header">
    <div class="logo">
        <h1>NET 269</h1>
    </div>
    <nav class="nav-menu">
        <ul>
            <li><a href="${pageContext.request.contextPath}/home">TRANG CHU</a></li>
            <% if (Boolean.TRUE.equals(session.getAttribute("canManageCustomers"))) { %>
                <li><a href="${pageContext.request.contextPath}/khach-hang">QL KHACH HANG</a></li>
            <% } %>
            <li><a href="#">DIA DIEM</a></li>
            <li><a href="#">GAMES MOI</a></li>
            <li><a href="#">DICH VU</a></li>
            <li><a href="#">FACEBOOK</a></li>
        </ul>
    </nav>
    <div class="search-bar">
        <input type="text" placeholder="Tim kiem...">
        <button><i class="fas fa-search"></i></button>
    </div>
    <div class="auth-links">
        <% if (session.getAttribute("username") != null) { %>
            <a href="giohang.jsp" class="cart-icon">
                <i class="fas fa-shopping-cart"></i>
                <%
                ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
                int cartCount = (cart != null) ? cart.size() : 0;
                if (cartCount > 0) {
                %>
                <span class="cart-count" id="cart-count"><%= cartCount %></span>
                <% } %>
            </a>
            <div class="user-profile">
                <a href="profile.jsp" class="avatar">
                    <%
                    String sdt = (String) session.getAttribute("username");
                    String customerName = "";
                    try {
                        Connection conn = DBConnect.getConnection();
                        PreparedStatement stmt = conn.prepareStatement("SELECT tenKhachHang FROM KhachHang WHERE sdt = ?");
                        stmt.setString(1, sdt);
                        ResultSet rs = stmt.executeQuery();
                        if (rs.next()) {
                            customerName = rs.getString("tenKhachHang");
                        }
                        rs.close();
                        stmt.close();
                        conn.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String[] nameParts = customerName.split(" ");
                    String initials = "";
                    if (nameParts.length > 1) {
                        initials += nameParts[0].substring(0, 1).toUpperCase();
                        initials += nameParts[nameParts.length - 1].substring(0, 1).toUpperCase();
                    } else if (customerName.length() > 0) {
                        initials = customerName.substring(0, 1).toUpperCase();
                    } else {
                        initials = "K";
                    }
                    %>
                    <%= initials %>
                </a>
                <div class="welcome-text">
                    <span>Xin chao,</span>
                    <span class="username"><%= customerName %></span>
                </div>
            </div>
            <a href="dangxuat" class="auth-btn">Dang xuat</a>
        <% } else { %>
            <a href="#" onclick="showLoginMessage(); return false;" class="cart-icon">
                <i class="fas fa-shopping-cart"></i>
            </a>
            <a href="dangnhap.jsp" class="auth-btn">Dang nhap</a>
            <a href="dangki.jsp" class="auth-btn">Dang ky</a>
        <% } %>
    </div>
</header>
