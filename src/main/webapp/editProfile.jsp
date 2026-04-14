<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="java.sql.*" %>
<%@ page import="util.DBConnect" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Chỉnh sửa thông tin - NET 269</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/profile.css">
</head>
<body>
    <jsp:include page="includes/header.jsp" />
    
    <div class="profile-container">
        <div class="profile-header">
            <h1>Chỉnh sửa thông tin cá nhân</h1>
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
                String sql = "SELECT kh.* FROM KhachHang kh WHERE kh.sdt = ?";
                pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, sdt);
                rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    pageContext.setAttribute("tenKhachHang", rs.getString("tenKhachHang"));
                    pageContext.setAttribute("email", rs.getString("email"));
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
        
        <form action="updateProfile" method="POST" class="edit-form">
            <div class="form-group">
                <label for="sdt">Số điện thoại:</label>
                <input type="text" id="sdt" name="sdt" value="${sessionScope.username}" readonly>
            </div>
            
            <div class="form-group">
                <label for="tenKhachHang">Tên khách hàng:</label>
                <input type="text" id="tenKhachHang" name="tenKhachHang" value="${tenKhachHang}" required>
            </div>
            
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" value="${email}" required>
            </div>
            
            <div class="form-group">
                <label for="matKhau">Mật khẩu mới (để trống nếu không đổi):</label>
                <input type="password" id="matKhau" name="matKhau">
            </div>
            
            <div class="form-group">
                <label for="xacNhanMatKhau">Xác nhận mật khẩu mới:</label>
                <input type="password" id="xacNhanMatKhau" name="xacNhanMatKhau">
            </div>
            
            <div class="button-group">
                <button type="submit" class="save-button">
                    <i class="fas fa-save"></i> Lưu thay đổi
                </button>
                <button type="button" class="cancel-button" onclick="location.href='profile.jsp'">
                    <i class="fas fa-times"></i> Hủy
                </button>
            </div>
        </form>
    </div>
    
    <jsp:include page="includes/footer.jsp" />
</body>
</html> 