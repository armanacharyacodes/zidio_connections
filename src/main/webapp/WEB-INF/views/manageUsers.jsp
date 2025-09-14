<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Manage Users</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body{background:#f7f9fc;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif;}
        .card-page{background:#fff;max-width:600px;margin:60px auto;padding:40px 30px;border-radius:10px;box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);}
        .card-page h2{margin-bottom:30px;font-weight:600;color:#2c3e50;text-align:center;}
        .btn-xl{padding:12px 0;font-size:16px;border-radius:7px;min-width:220px;}
    </style>
</head>
<body>
<div class="card-page">
    <h2>Manage Users</h2>
    <div class="d-flex justify-content-center gap-3 flex-wrap">
        <a href="/admin/manageRecruiters" class="btn btn-primary btn-xl">Manage Recruiters</a>
        <a href="/admin/manageJobSeekers" class="btn btn-success btn-xl">Manage Job Seekers</a>
    </div>

</div>
<div class="text-center mb-3">
    <a href="/admin/dashboard" class="btn btn-outline-secondary btn-sm">
        <i class="fa-solid fa-arrow-left-long"></i> Back to Dashboard
    </a>
</div>
</body>
</html>