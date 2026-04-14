<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sach khach hang - NET 269</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/customer-list.css">
</head>
<body>
    <jsp:include page="includes/header.jsp" />
    <c:url var="exportUrl" value="/khach-hang/export">
        <c:param name="keyword" value="${keyword}" />
    </c:url>

    <div class="customer-page">
        <div class="customer-page__header">
            <div>
                <p class="customer-page__eyebrow">Quan ly khach hang</p>
                <h1>Danh sach khach hang</h1>
                <p class="customer-page__description">Xem nhanh thong tin khach hang, tim kiem theo ma, ten, so dien thoai hoac email va xuat file Excel de luu tru.</p>
            </div>
            <a class="customer-export-btn" href="${exportUrl}">
                <i class="fas fa-file-export"></i>
                Xuat file Excel
            </a>
        </div>

        <div class="customer-toolbar">
            <form action="${pageContext.request.contextPath}/khach-hang" method="get" class="customer-search-form">
                <div class="customer-search-box">
                    <i class="fas fa-search"></i>
                    <input type="text" name="keyword" value="${keyword}" placeholder="Tim theo ma khach hang, ten, so dien thoai hoac email">
                </div>
                <button type="submit" class="customer-search-btn">Tim kiem</button>
            </form>

            <div class="customer-summary">
                <span>Tong khach hang</span>
                <strong>${customers.size()}</strong>
            </div>
        </div>

        <div class="customer-table-wrapper">
            <table class="customer-table">
                <thead>
                    <tr>
                        <th>Ma KH</th>
                        <th>Ten khach hang</th>
                        <th>So dien thoai</th>
                        <th>Email</th>
                        <th>So gio choi</th>
                        <th>So du</th>
                        <th>Loai khach hang</th>
                    </tr>
                </thead>
                <tbody>
                    <c:choose>
                        <c:when test="${not empty customers}">
                            <c:forEach var="customer" items="${customers}">
                                <tr>
                                    <td>${customer.maKhachHang}</td>
                                    <td>${customer.tenKhachHang}</td>
                                    <td>${customer.sdt}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty customer.email}">
                                                ${customer.email}
                                            </c:when>
                                            <c:otherwise>Chua cap nhat</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td><fmt:formatNumber value="${customer.soGioChoi}" minFractionDigits="0" maxFractionDigits="2" /></td>
                                    <td><fmt:formatNumber value="${customer.soDu}" type="number" maxFractionDigits="0" /> VND</td>
                                    <td>
                                        <span class="customer-badge">${empty customer.tenLoaiKhachHang ? 'Chua phan loai' : customer.tenLoaiKhachHang}</span>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="7" class="customer-empty">
                                    Khong tim thay khach hang phu hop.
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </tbody>
            </table>
        </div>
    </div>

    <jsp:include page="includes/footer.jsp" />
</body>
</html>
