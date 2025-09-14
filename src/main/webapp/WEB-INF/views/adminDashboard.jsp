<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body{font-family:Arial,Helvetica,sans-serif;margin:0;padding:0;background:#f4f6f9;}
        .header{background:#2c3e50;color:#fff;padding:20px;text-align:center;}
        .container{display:flex;justify-content:space-around;margin:40px auto;max-width:1000px;}
        .card{background:#fff;padding:30px;border-radius:8px;box-shadow:0 2px 6px rgba(0,0,0,.1);text-align:center;width:180px;}
        .card h2{margin:0 0 10px;font-size:18px;color:#333;}
        .card p{font-size:26px;font-weight:bold;color:#2c3e50;}
        .actions{text-align:center;margin-top:40px;}
        .actions a{display:inline-block;margin:10px;padding:12px 25px;background:#3498db;color:#fff;text-decoration:none;border-radius:5px;transition:background .3s;}
        .actions a:hover{background:#2980b9;}
    </style>
</head>
<body>
    <div class="header"><h1>Admin Dashboard</h1></div>
    <div class="container">
        <div class="card"><h2>Recruiters</h2><p>${recruiterCount}</p></div>
        <div class="card"><h2>Job Seekers</h2><p>${jobSeekerCount}</p></div>
        <div class="card"><h2>Admins</h2><p>${adminCount}</p></div>
        <div class="card"><h2>Job Posts</h2><p>${jobPostCount}</p></div>
        <div class="card"><h2>Applications</h2><p>${applicationCount}</p></div>
    </div>
    <div class="actions">
        <a href="/admin/manageUsers">Manage Users</a>
        <a href="/admin/jobPosts/all">All Jobs</a>
        <a href="/admin/applications/all">Applications</a>
        <a href="/admin/logout">Logout</a>
    </div>
</body>
</html>