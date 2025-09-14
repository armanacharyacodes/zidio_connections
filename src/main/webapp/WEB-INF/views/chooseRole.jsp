<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Choose Role</title>
  <style>
    body{font-family:Arial;background:#f4f6f9;display:flex;align-items:center;justify-content:center;height:100vh;}
    .card{background:#fff;padding:40px;border-radius:8px;box-shadow:0 8px 30px rgba(0,0,0,.08);text-align:center;}
    .card h2{margin-bottom:30px;font-size:22px;color:#333;}
    .roleBtn{display:block;width:220px;margin:12px auto;padding:12px 20px;border:none;border-radius:6px;font-size:15px;font-weight:600;cursor:pointer;transition:.3s;}
    .admin{background:#e74c3c;color:#fff;}
    .recruiter{background:#3498db;color:#fff;}
    .jobseeker{background:#2ecc71;color:#fff;}
    .roleBtn:hover{opacity:.9;}
  </style>
</head>
<body>
<div class="card">
  <h2>Login as</h2>
  <button class="roleBtn admin"
          onclick="location.href='${pageContext.request.contextPath}/admin/login'">
          Login as Admin
  </button>
  <button class="roleBtn recruiter"
  onclick="location.href='${pageContext.request.contextPath}/recruiter/login'">
  Recruiter
  </button>
  <button class="roleBtn jobseeker"
  onclick="location.href='${pageContext.request.contextPath}/jobseeker/login'">
  Job Seeker
  </button>
</div>
<script>
  function go(role){
      localStorage.setItem('chosenRole','ROLE_'+role);
      window.location.href='${pageContext.request.contextPath}/login.jsp?role=ROLE_'+role;
  }
</script>
</body>
</html>