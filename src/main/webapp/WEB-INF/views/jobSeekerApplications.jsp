<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>My Applications</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body{background:#f7f9fc;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif;}
    .table-box{background:#fff;border-radius:10px;box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);padding:25px;margin:40px auto;max-width:1140px;}
    .table-box h4{margin-bottom:20px;font-weight:600;color:#2c3e50;}
    .table thead th{background:#eaecf4;color:#2c3e50;font-weight:600;border:0;}
    .badge-applied{background:#3498db;}
    .badge-shortlisted{background:#f39c12;}
    .badge-rejected{background:#e74a3b;}
    .badge-hired{background:#1cc88a;}
  </style>
</head>
<body>
<div class="table-box">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h4>My Applications</h4>
    <c:if test="${not empty success}">
      <div class="alert alert-success alert-dismissible fade show" role="alert">
        Application submitted successfully!
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
      </div>
    </c:if>
    <a href="/jobseeker/dashboard" class="btn btn-outline-secondary btn-sm">
      <i class="fa-solid fa-arrow-left-long"></i> Back to Dashboard
    </a>
  </div>

  <div class="table-responsive">
    <table class="table table-hover align-middle text-center">
      <thead>
        <tr><th>ID</th><th>Job Title</th><th>Company</th><th>Applied On</th><th>Status</th></tr>
      </thead>
      <tbody>
        <c:forEach var="a" items="${applications}">
          <c:set var="job" value="${jobMap[a.jobId]}"/>
          <tr>
            <td>${a.id}</td>
            <td>${job.jobTitle}</td>
            <td>${job.companyName}</td>
            <td>${a.appliedDate}</td>
            <td>
              <span class="badge
                <c:choose>
                  <c:when test="${a.status=='APPLIED'}">badge-applied</c:when>
                  <c:when test="${a.status=='SHORTLISTED'}">badge-shortlisted</c:when>
                  <c:when test="${a.status=='REJECTED'}">badge-rejected</c:when>
                  <c:when test="${a.status=='HIRED'}">badge-hired</c:when>
                </c:choose> text-white">
                ${a.status}
              </span>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>