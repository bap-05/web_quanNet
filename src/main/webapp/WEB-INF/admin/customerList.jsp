<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sach khach hang - Admin</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/customer-list.css?v=20260413-card-action-v4">
</head>
<body>
    <jsp:include page="/includes/admin-header.jsp" />
    <c:url var="exportUrl" value="/khach-hang/export">
        <c:param name="keyword" value="${keyword}" />
    </c:url>
    <c:url var="exportExcelUrl" value="/khach-hang/export">
        <c:param name="keyword" value="${keyword}" />
        <c:param name="format" value="xlsx" />
    </c:url>
    <c:url var="exportCsvUrl" value="/khach-hang/export">
        <c:param name="keyword" value="${keyword}" />
        <c:param name="format" value="csv" />
    </c:url>
    <c:url var="exportPdfUrl" value="/khach-hang/export">
        <c:param name="keyword" value="${keyword}" />
        <c:param name="format" value="pdf" />
    </c:url>

    <main class="customer-page">
        <section class="customer-stage">
            <div class="customer-stage__glow"></div>
            <div class="customer-stage__heading">
                <p class="customer-stage__eyebrow">CONTROL ROOM</p>
                <h1>Danh sách khách hàng</h1>
                <p class="customer-stage__description">
                    Giao diện theo dõi khách hàng.
                </p>
            </div>

            <c:if test="${param.updated == '1'}">
                <div class="customer-success-banner">
                    <i class="fas fa-check-circle"></i>
                    <span>Cap nhat khach hang thanh cong.</span>
                </div>
            </c:if>

            <c:if test="${param.added == '1'}">
                <div class="customer-success-banner">
                    <i class="fas fa-user-plus"></i>
                    <span>Them khach hang thanh cong.</span>
                </div>
            </c:if>

            <c:if test="${param.deleted == '1'}">
                <div class="customer-success-banner">
                    <i class="fas fa-user-times"></i>
                    <span>Da xoa khach hang.</span>
                </div>
            </c:if>

            <c:if test="${param.deleteError == '1'}">
                <div class="customer-success-banner customer-success-banner--danger">
                    <i class="fas fa-exclamation-triangle"></i>
                    <span>Khong the xoa khach hang nay.</span>
                </div>
            </c:if>

            <div class="customer-stage__actions">
                <form action="${pageContext.request.contextPath}/khach-hang" method="get" class="customer-search-form">
                    <div class="customer-search-box">
                        <i class="fas fa-search"></i>
                        <input type="text" name="keyword" value="${keyword}" placeholder="Tìm theo mã KH, tên, số điện thoại, email">
                    </div>
                    <button type="submit" class="customer-search-btn">Tìm kiếm</button>
                </form>
                <div class="customer-export-group">
                    <a class="customer-export-btn customer-export-btn--create" href="${pageContext.request.contextPath}/khach-hang/add">
                        <i class="fas fa-user-plus"></i>
                        Them moi
                    </a>
                    <a class="customer-export-btn" href="${exportExcelUrl}">
                        <i class="fas fa-file-excel"></i>
                        Excel
                    </a>
                    <a class="customer-export-btn customer-export-btn--alt" href="${exportCsvUrl}">
                        <i class="fas fa-file-csv"></i>
                        CSV
                    </a>
                    <a class="customer-export-btn customer-export-btn--pdf" href="${exportPdfUrl}">
                        <i class="fas fa-file-pdf"></i>
                        PDF
                    </a>
                </div>
            </div>

            <div class="customer-stats">
                <article class="stat-tile">
                    <p>Tổng khách hàng</p>
                    <strong>${customers.size()}</strong>
                </article>
            </div>
        </section>

        <section class="customer-cloud">
            <c:choose>
                <c:when test="${not empty customers}">
                    <c:forEach var="customer" items="${customers}">
                        <article class="customer-orb" tabindex="0" role="button" aria-expanded="false">
                            <div class="customer-orb__head">
                                <div>
                                    <p class="customer-orb__id">${customer.maKhachHang}</p>
                                    <h2>${customer.tenKhachHang}</h2>
                                </div>
                                <span class="customer-tier">${empty customer.tenLoaiKhachHang ? 'Chua phan loai' : customer.tenLoaiKhachHang}</span>
                            </div>

                            <div class="customer-orb__chips">
                                <span><i class="fas fa-phone-alt"></i> ${customer.sdt}</span>
                                <span><i class="fas fa-envelope"></i>
                                    <c:choose>
                                        <c:when test="${not empty customer.email}">${customer.email}</c:when>
                                        <c:otherwise>Chua cap nhat</c:otherwise>
                                    </c:choose>
                                </span>
                            </div>

                            <div class="customer-orb__actions customer-orb__actions--menu">
                                <c:url var="editCustomerUrl" value="/khach-hang/edit">
                                    <c:param name="maKhachHang" value="${customer.maKhachHang}" />
                                    <c:param name="keyword" value="${keyword}" />
                                </c:url>
                                <a class="customer-edit-link" href="${editCustomerUrl}" data-customer-action="true" title="Cap nhat" aria-label="Cap nhat">
                                    <span class="customer-action-icon customer-action-icon--edit"><i class="fas fa-edit"></i></span>
                                </a>
                                <form class="customer-delete-form" action="${pageContext.request.contextPath}/khach-hang/delete" method="post" onsubmit="return confirm('Ban co chac muon xoa khach hang nay?');" data-customer-action="true">
                                    <input type="hidden" name="maKhachHang" value="${customer.maKhachHang}">
                                    <input type="hidden" name="keyword" value="${keyword}">
                                    <button type="submit" class="customer-delete-link" title="Xoa" aria-label="Xoa">
                                        <span class="customer-action-icon customer-action-icon--delete"><i class="fas fa-trash-alt"></i></span>
                                    </button>
                                </form>
                            </div>

                            <div class="customer-orb__metrics">
                                <div>
                                    <p>So gio choi</p>
                                    <strong><fmt:formatNumber value="${customer.soGioChoi}" minFractionDigits="0" maxFractionDigits="2" /></strong>
                                </div>
                                <div>
                                    <p>So du</p>
                                    <strong><fmt:formatNumber value="${customer.soDu}" type="number" maxFractionDigits="0" /> VND</strong>
                                </div>
                            </div>
                        </article>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <div class="customer-empty">
                        <i class="fas fa-user-slash"></i>
                        <h3>Khong tim thay khach hang phu hop</h3>
                        <p>Thu doi tu khoa tim kiem hoac xoa bo loc hien tai de xem toan bo du lieu.</p>
                    </div>
                </c:otherwise>
            </c:choose>
        </section>
    </main>

    <script>
        (function () {
            const cards = document.querySelectorAll('.customer-orb');

            function closeAll(exceptCard) {
                cards.forEach(function (card) {
                    if (card !== exceptCard) {
                        card.classList.remove('is-open');
                        card.setAttribute('aria-expanded', 'false');
                    }
                });
            }

            cards.forEach(function (card) {
                card.addEventListener('click', function (event) {
                    const interactiveTarget = event.target.closest('[data-customer-action="true"]');
                    if (interactiveTarget) {
                        return;
                    }

                    const isOpen = card.classList.contains('is-open');
                    closeAll(card);
                    card.classList.toggle('is-open', !isOpen);
                    card.setAttribute('aria-expanded', String(!isOpen));
                });

                card.addEventListener('keydown', function (event) {
                    if (event.key !== 'Enter' && event.key !== ' ') {
                        return;
                    }

                    event.preventDefault();
                    const isOpen = card.classList.contains('is-open');
                    closeAll(card);
                    card.classList.toggle('is-open', !isOpen);
                    card.setAttribute('aria-expanded', String(!isOpen));
                });
            });

            document.addEventListener('click', function (event) {
                if (!event.target.closest('.customer-orb')) {
                    closeAll(null);
                }
            });
        })();
    </script>

    <jsp:include page="/includes/footer.jsp" />
</body>
</html>
