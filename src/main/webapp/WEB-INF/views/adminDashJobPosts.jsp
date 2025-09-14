<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>All Job Posts</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body{background:#f7f9fc;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif;}
        .table-box{background:#fff;border-radius:10px;box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);padding:25px;margin:40px auto;max-width:1140px;}
        .table-box h4{margin-bottom:20px;font-weight:600;color:#2c3e50;}
        .table thead th{background:#eaecf4;color:#2c3e50;font-weight:600;border:0;}
    </style>
</head>
<body>
<div class="table-box">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h4>All Job Posts</h4>
        <a href="/admin/dashboard" class="btn btn-outline-secondary btn-sm">
            <i class="fa-solid fa-arrow-left-long"></i> Back to Dashboard
        </a>
    </div>

    <div class="table-responsive">
        <table class="table table-hover align-middle text-center">
            <thead>
            <tr>
                <th>ID</th><th>Title</th><th>Company</th><th>Location</th><th>Remote</th><th>Type</th><th>Posted On</th><th>Deadline</th><th>Active</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="j" items="${jobPosts}">
                <tr>
                    <td>${j.id}</td>
                    <td>${j.jobTitle}</td>
                    <td>${j.companyName}</td>
                    <td>${j.jobLocation}</td>
                    <td>${j.remote ? 'Yes' : 'No'}</td>
                    <td>${j.jobType}</td>
                    <td>${j.postedDate}</td>
                    <td>${j.deadlineDate}</td>
                    <td>${j.active ? 'Yes' : 'No'}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>