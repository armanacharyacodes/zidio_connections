<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>User Registration</title>
  <style>
    body{font-family:Arial;background:#f4f6f9;display:flex;align-items:center;justify-content:center;height:100vh;}
    .card{background:#fff;padding:40px;border-radius:8px;box-shadow:0 8px 30px rgba(0,0,0,.08);width:350px;}
    .card h2{margin-bottom:25px;font-size:22px;color:#333;text-align:center;}
    .form-group{margin-bottom:15px;text-align:left;}
    label{display:block;font-size:14px;color:#555;margin-bottom:6px;}
    input{width:100%;padding:10px;border:1px solid #ddd;border-radius:5px;font-size:14px;}
    button{width:100%;padding:12px;border:none;border-radius:6px;background:#3498db;color:#fff;font-size:15px;font-weight:600;cursor:pointer;transition:.3s;}
    button:hover{opacity:.9;}
    .note{text-align:center;font-size:13px;margin-top:15px;color:#777;}
  </style>
</head>
<body>
<div class="card">
  <h2>Create Account</h2>
  <form action="${pageContext.request.contextPath}/register" method="post">
    <div class="form-group">
      <label for="userName">Username</label>
      <input type="text" id="userName" name="userName" required>
    </div>

    <div class="form-group">
      <label for="userEmail">Email</label>
      <input type="email" id="userEmail" name="userEmail" required>
    </div>

    <div class="form-group">
      <label for="password">Password</label>
      <input type="password" id="password" name="password" required>
    </div>

    <!-- Role is hidden, can default to JOBSEEKER -->
    <input type="hidden" name="role" value="JOBSEEKER"/>

    <button type="submit">Register</button>
  </form>

  <div class="note">
    Already have an account? <a href="${pageContext.request.contextPath}/login">Login</a>
  </div>
</div>
</body>
</html>
