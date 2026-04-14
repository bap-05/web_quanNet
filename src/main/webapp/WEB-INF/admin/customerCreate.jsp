<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Them khach hang - Admin</title>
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
                    <h1>Them khach hang</h1>
                    <p>Tao khach hang moi cho he thong, mac dinh so gio choi va so du la 0.</p>
                </div>
                <a class="customer-edit-back" href="${pageContext.request.contextPath}/khach-hang">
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

            <form class="customer-edit-form" action="${pageContext.request.contextPath}/khach-hang/add" method="post">
                <div class="customer-edit-grid">
                    <label>
                        <span>Ma khach hang</span>
                        <input type="text" name="maKhachHang" value="${formCustomerId}" required>
                    </label>
                    <label>
                        <span>Ten khach hang</span>
                        <input type="text" name="tenKhachHang" value="${formTenKhachHang}" required>
                    </label>
                    <label>
                        <span>So dien thoai</span>
                        <input type="text" name="sdt" value="${formSdt}" maxlength="10" required>
                    </label>
                    <label>
                        <span>Email</span>
                        <input type="email" name="email" value="${formEmail}" required>
                    </label>
                    <label>
                        <span>Loai khach hang</span>
                        <select name="maLoaiKhachHang" required>
                            <option value="">-- Chon loai khach hang --</option>
                            <c:forEach var="type" items="${customerTypes}">
                                <option value="${type.maLoaiKhachHang}" ${type.maLoaiKhachHang == formMaLoaiKhachHang ? 'selected' : ''}>
                                    ${type.tenLoaiKhachHang}
                                </option>
                            </c:forEach>
                        </select>
                    </label>
                    <label>
                        <span>Mat khau khoi tao</span>
                        <input type="password" name="matKhau" required>
                    </label>
                    <label>
                        <span>Xac nhan mat khau</span>
                        <input type="password" name="xacNhanMatKhau" required>
                    </label>
                </div>

                <div class="customer-edit-summary">
                    <div>
                        <span>So gio choi</span>
                        <strong>0</strong>
                    </div>
                    <div>
                        <span>So du</span>
                        <strong>0 VND</strong>
                    </div>
                    <div>
                        <span>Trang thai</span>
                        <strong>Moi tao</strong>
                    </div>
                </div>

                <div class="customer-edit-actions">
                    <button type="submit" class="customer-edit-save">
                        <i class="fas fa-plus-circle"></i>
                        Them khach hang
                    </button>
                    <a class="customer-edit-cancel" href="${pageContext.request.contextPath}/khach-hang">
                        Huy
                    </a>
                </div>
            </form>
        </section>
    </main>

    <jsp:include page="/includes/footer.jsp" />
</body>
</html>