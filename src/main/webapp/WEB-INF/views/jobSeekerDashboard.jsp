<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Job-Seeker Dashboard</title>
    <style>
        body{font-family:Arial,Helvetica,sans-serif;margin:0;padding:0;background:#f4f6f9;}
        .header{background:#2ecc71;color:#fff;padding:20px;text-align:center;}
        .container{display:flex;justify-content:space-around;margin:40px auto;max-width:600px;}
        .card{background:#fff;padding:30px;border-radius:8px;box-shadow:0 2px 6px rgba(0,0,0,.1);text-align:center;width:180px;}
        .card h2{margin:0 0 10px;font-size:18px;color:#333;}
        .card p{font-size:26px;font-weight:bold;color:#2ecc71;}
        .actions{text-align:center;margin-top:40px;}
        .actions a{display:inline-block;margin:10px;padding:12px 25px;background:#3498db;color:#fff;text-decoration:none;border-radius:5px;transition:background .3s;}
        .actions a:hover{background:#2980b9;}
    </style>
</head>
<body>

    <div class="header"><h1>Job-Seeker Dashboard</h1></div>
    <div class="container">
        <div class="card">
            <h2>Job Posts</h2>
            <p>${jobPostCount}</p>
        </div>
    </div>

    <!--  SINGLE actions block  -->
    <div class="actions">
        <a href="${pageContext.request.contextPath}/jobseeker/browseJobs">Browse Jobs</a>
        <a href="/admin/manageJobSeekers" class="btn btn-success btn-xl">Edi details</a>
        <a href="${pageContext.request.contextPath}/jobseeker/logout"
           onclick="localStorage.removeItem('authToken');
                    localStorage.removeItem('userId');">
           Logout
        </a>

    </div>
</body>
</html>