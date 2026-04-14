+426u78p0-ơ]=<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cap nhat khach hang - Admin</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/customer-edit.css?v=20260413-1">
</head>
<body>
    <jsp:include page="/includes/admin-header.jsp" />

    <main class="customer-edit-page">
        <section class="customer-edit-panel">
            <div class="customer-edit-panel__header">
                <div>
                    <p class="customer-edit-panel__eyebrow">ADMIN CONTROL</p>
                    <h1>Cap nhat khach hang</h1>
                    <p>Chinh sua thong tin co ban, loai khach va mat khau neu can.</p>
                </div>
                <a class="customer-edit-back" href="${pageContext.request.contextPath}/khach-hang?keyword=${keyword}">
                    <i class="fas fa-arrow-left"></i>
                    Quay lai danh sach
                </a>
            </div>

            <c:if test="${not empty errorMessage}">
                <div class="customer-edit-alert customer-edit-alert--error">
                    <i class="fas fa-exclamation-triangle"></i>
                    <span>${errorMessage}</span>
                </div>
            </c:if>

            <form class="customer-edit-form" action="${pageContext.request.contextPath}/khach-hang/edit" method="post">
                <input type="hidden" name="keyword" value="${keyword}">
                <input type="hidden" name="maKhachHang" value="${customer.maKhachHang}">

                <div class="customer-edit-grid">
                    <label>
                        <span>Ma khach hang</span>
                        <input type="text" value="${customer.maKhachHang}" readonly>
                    </label>
                    <label>
                        <span>Ten khach hang</span>
                        <input type="text" name="tenKhachHang" value="${customer.tenKhachHang}" required>
                    </label>
                    <label>
                        <span>So dien thoai</span>
                        <input type="text" name="sdt" value="${customer.sdt}" maxlength="10" required>
                    </label>
                    <label>
                        <span>Email</span>
                        <input type="email" name="email" value="${customer.email}" required>
                    </label>
                    <label>
                        <span>Loai khach hang</span>
                        <select name="maLoaiKhachHang" required>
                            <option value="">-- Chon loai khach hang --</option>
                            <c:forEach var="type" items="${customerTypes}">
                                <option value="${type.maLoaiKhachHang}" ${type.maLoaiKhachHang == customer.maLoaiKhachHang ? 'selected' : ''}>
                                    ${type.tenLoaiKhachHang}
                                </option>
                            </c:forEach>
                        </select>
                    </label>
                    <label>
                        <span>Mat khau moi (khong bat buoc)</span>
                        <input type="password" name="matKhauMoi" placeholder="De trong neu khong doi mat khau">
                    </label>
                    <label>
                        <span>Xac nhan mat khau moi</span>
                        <input type="password" name="xacNhanMatKhau" placeholder="Nhap lai mat khau moi">
                    </label>
                </div>

                <div class="customer-edit-summary">
                    <div>
                        <span>So gio choi</span>
                        <strong>${customer.soGioChoi}</strong>
                    </div>
                    <div>
                        <span>So du</span>
                        <strong>${customer.soDu} VND</strong>
                    </div>
                    <div>
                        <span>Loai hien tai</span>
                        <strong>${empty customer.tenLoaiKhachHang ? 'Chua phan loai' : customer.tenLoaiKhachHang}</strong>
                    </div>
                </div>

                <div class="customer-edit-actions">
                    <button type="submit" class="customer-edit-save">
                        <i class="fas fa-save"></i>
                        Luu thay doi
                    </button>
                    <a class="customer-edit-cancel" href="${pageContext.request.contextPath}/khach-hang?keyword=${keyword}">
                        Huy
                    </a>
                </div>
            </form>
        </section>
    </main>

    <jsp:include page="/includes/footer.jsp" />
</body>
</html>