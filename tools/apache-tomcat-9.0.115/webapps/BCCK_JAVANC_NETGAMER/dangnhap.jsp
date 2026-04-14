<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Đăng Nhập</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dangnhap.css">
  <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.1.1/css/all.css" integrity="sha384-O8whS3fhG2OnA5Kas0Y9l3cfpmYjapjI0E4theH4iuMD+pLhbf6JI0jIMfYcK3yZ" crossorigin="anonymous">
</head>
<body>
  <div class="login-container">
    <h2>Đăng Nhập</h2>
    <p>Đăng nhập để sử dụng máy</p>
    <% if (request.getAttribute("error") != null) { %>
      <p style="color: red;"><%= request.getAttribute("error") %></p>
    <% } %>
    <form class="login-form" action="${pageContext.request.contextPath}/dangnhap" method="post">
      <div class="form-group">
        <div class="label-container">
          <i class="fa fa-user"></i>
          <label for="username">Số điện thoại</label>
        </div>
        <div class="input-container">
          <input type="text" id="username" name="username" placeholder="0123456789" required>
        </div>
      </div>
      <div class="form-group">
        <div class="label-container">
            <i class="fa fa-key"></i>
            <label for="password">Mật khẩu</label>
        </div>
        <div class="input-container">
          <input type="password" 
                 class="password-field" 
                 name="password" 
                 placeholder="Password" 
                 required
                 autocomplete="new-password"
                 data-lpignore="true"
                 data-form-type="other">
          <i class="fa fa-eye toggle-password"></i>
        </div>
      </div>
      <button class="btn" type="submit">Đăng Nhập</button>
    </form>
    <p>Chưa có tài khoản? <a href="${pageContext.request.contextPath}/dangki.jsp">Đăng ký</a></p>
  </div>

  <script src="${pageContext.request.contextPath}/assets/javascript/eye-toggle.js"></script>
</body>
</html>