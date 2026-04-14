<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnect" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thông tin cá nhân - NET 269</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/profile.css">
</head>
<body>
    <jsp:include page="includes/header.jsp" />
    
    <div class="profile-container">
        <div class="profile-header">
            <h1>Thông tin cá nhân</h1>
        </div>
        
        <%
            // Kiểm tra đăng nhập
            String sdt = (String) session.getAttribute("username");
            if (sdt == null) {
                response.sendRedirect("dangnhap.jsp");
                return;
            }

            // Lấy thông tin khách hàng từ database
            Connection conn = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;
            
            try {
                conn = DBConnect.getConnection();
                String sql = "SELECT kh.*, lkh.tenLoaiKhachHang FROM KhachHang kh " +
                           "LEFT JOIN LoaiKhachHang lkh ON kh.maLoaiKhachHang = lkh.maLoaiKhachHang " +
                           "WHERE kh.sdt = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, sdt);
                rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    pageContext.setAttribute("tenKhachHang", rs.getString("tenKhachHang"));
                    pageContext.setAttribute("email", rs.getString("email"));
                    pageContext.setAttribute("loaiKhachHang", rs.getString("tenLoaiKhachHang"));
                    pageContext.setAttribute("soGioChoi", rs.getDouble("soGioChoi"));
                    pageContext.setAttribute("soDu", rs.getDouble("soDu"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (pstmt != null) pstmt.close();
                    if (conn != null) conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        %>
        
        <div class="profile-info">
            <div class="info-group">
                <span class="info-label">Số điện thoại:</span>
                <span class="info-value">${sessionScope.username}</span>
            </div>
            
            <div class="info-group">
                <span class="info-label">Tên khách hàng:</span>
                <span class="info-value">${tenKhachHang}</span>
            </div>
            
            <div class="info-group">
                <span class="info-label">Email:</span>
                <span class="info-value">${email}</span>
            </div>
            
            <div class="info-group">
                <span class="info-label">Loại khách hàng:</span>
                <span class="info-value">${loaiKhachHang}</span>
            </div>
            
            <div class="info-group">
                <span class="info-label">Số giờ chơi:</span>
                <span class="info-value">${soGioChoi} giờ</span>
            </div>
            
            <div class="info-group">
                <span class="info-label">Số dư tài khoản:</span>
                <span class="info-value">${soDu} VNĐ</span>
            </div>
        </div>
        
        <button class="edit-button" onclick="location.href='editProfile.jsp'">
            <i class="fas fa-edit"></i> Chỉnh sửa thông tin
        </button>
    </div>
    
    <jsp:include page="includes/footer.jsp" />
</body>
</html> 