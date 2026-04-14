<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="model.CartItem" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Giỏ hàng - NET 269</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/cart.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <style>
        .success-message {
            background: #2ecc71;
            color: white;
            padding: 20px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
            display: none;
        }
        
        .success-message i {
            font-size: 24px;
            margin-right: 10px;
        }
        
        .error-message {
            background: #e74c3c;
            color: white;
            padding: 20px;
            border-radius: 10px;
            text-align: center;
            margin-bottom: 20px;
            display: none;
        }

        .success-message.show,
        .error-message.show {
            display: block;
        }
    </style>
</head>
<body>
    <jsp:include page="includes/header.jsp" />
    
    <div class="cart-container">
        <h1 class="cart-title">Giỏ hàng của bạn</h1>
        
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="success-message show">
                <i class="fas fa-check-circle"></i>
                ${sessionScope.successMessage}
            </div>
            <% session.removeAttribute("successMessage"); %>
        </c:if>
        
        <c:if test="${not empty sessionScope.errorMessage}">
            <div class="error-message show">
                <i class="fas fa-exclamation-circle"></i>
                ${sessionScope.errorMessage}
            </div>
            <% session.removeAttribute("errorMessage"); %>
        </c:if>
        
        <%
            ArrayList<CartItem> cart = (ArrayList<CartItem>) session.getAttribute("cart");
            if (cart == null || cart.isEmpty()) {
        %>
            <div class="empty-cart-message">
                <i class="fas fa-shopping-cart fa-3x" style="color: #95a5a6; margin-bottom: 20px;"></i>
                <p>Giỏ hàng của bạn đang trống</p>
                <a href="${pageContext.request.contextPath}/home" class="checkout-btn" style="max-width: 200px; margin: 20px auto;">
                    Tiếp tục mua sắm
                </a>
            </div>
        <%
            } else {
                double total = 0;
        %>
            <div class="cart-items-container">
                <div class="cart-items-header">
                    <h2 class="cart-section-title">Sản phẩm trong giỏ</h2>
                    <form action="clearCart" method="POST" class="clear-cart-form">
                         <button type="submit" class="clear-cart-btn">Xóa hết giỏ hàng</button>
                    </form>
                </div>
                
                <div class="cart-items">
                <% for (CartItem item : cart) {
                    total += item.getPrice() * item.getQuantity();
                %>
                <div class="cart-item">
                    <img src="${pageContext.request.contextPath}/<%= item.getImageUrl() %>" alt="<%= item.getName() %>">
                    <div class="item-details">
                        <h3 class="item-name"><%= item.getName() %></h3>
                        <p class="item-price"><fmt:formatNumber value="<%= item.getPrice() %>" type="currency" currencySymbol="đ"/></p>
                    </div>
                    <form action="updateCart" method="POST" class="quantity-controls">
                        <input type="hidden" name="itemId" value="<%= item.getId() %>">
                        <button type="submit" name="action" value="decrease" class="quantity-btn">
                            <i class="fas fa-minus"></i>
                        </button>
                        <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" readonly>
                        <button type="submit" name="action" value="increase" class="quantity-btn">
                            <i class="fas fa-plus"></i>
                        </button>
                        <button type="submit" name="action" value="remove" class="remove-btn" title="Xóa sản phẩm">
                            <i class="fas fa-trash"></i>
                        </button>
                    </form>
                </div>
                <% } %>
                </div>
            </div>

            <div class="cart-summary">
                <h3 class="summary-title">Tổng cộng</h3>
                <div class="total-amount">
                    <span class="total-label">Thành tiền:</span>
                    <span class="total-value"><fmt:formatNumber value="<%= total %>" type="currency" currencySymbol="đ"/></span>
                </div>
                <div class="checkout-actions">
                    <a href="${pageContext.request.contextPath}/home" class="checkout-btn" style="background: #95a5a6;">
                        Tiếp tục mua sắm
                    </a>
                    <% if (session.getAttribute("username") != null) { %>
                        <form action="thanhtoan" method="POST" style="margin-top: 10px;">
                            <button type="submit" class="checkout-btn">
                                <i class="fas fa-credit-card"></i> Xác nhận đặt món
                            </button>
                        </form>
                    <% } else { %>
                        <a href="dangnhap.jsp" class="checkout-btn" style="margin-top: 10px;">
                            <i class="fas fa-sign-in-alt"></i> Đăng nhập để đặt hàng
                        </a>
                    <% } %>
                </div>
            </div>
        <%
            }
        %>
    </div>

    <jsp:include page="includes/footer.jsp" />
</body>
</html>