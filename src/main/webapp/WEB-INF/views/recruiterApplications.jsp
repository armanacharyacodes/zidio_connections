<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Recruiter – Applications</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body{background:#f7f9fc;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif;}
    .table-box{background:#fff;border-radius:10px;box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);padding:25px;margin:40px auto;max-width:1140px;}
    .table-box h4{margin-bottom:20px;font-weight:600;color:#2c3e50;}
    .badge-applied{background:#3498db;}
    .badge-shortlisted{background:#f39c12;}
    .badge-rejected{background:#e74a3b;}
    .badge-hired{background:#1cc88a;}
  </style>
</head>
<body>
<div class="table-box">
  <h4>Applications for your jobs</h4>

  <c:if test="${not empty param.updated}">
    <div class="alert alert-success alert-dismissible fade show" role="alert">
      Status updated!
      <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
  </c:if>

  <div class="table-responsive">
    <table class="table table-hover align-middle text-center">
      <thead>
        <tr>
          <th>Job Title</th>
          <th>Candidate</th>
          <th>Applied On</th>
          <th>Status</th>
          <th>Change</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="a" items="${applications}">
          <tr>
            <td>${a.jobId}</td>   <!-- or fetch real title via a map later -->
            <td>${a.jobSeekerId}</td>
            <td>${a.appliedDate}</td>
            <td>
              <c:choose>
                <c:when test="${a.status=='APPLIED'}">
                  <span class="badge badge-applied text-white">${a.status}</span>
                </c:when>
                <c:when test="${a.status=='SHORTLISTED'}">
                  <span class="badge badge-shortlisted text-white">${a.status}</span>
                </c:when>
                <c:when test="${a.status=='REJECTED'}">
                  <span class="badge badge-rejected text-white">${a.status}</span>
                </c:when>
                <c:when test="${a.status=='HIRED'}">
                  <span class="badge badge-hired text-white">${a.status}</span>
                </c:when>
                <c:otherwise>
                  <span class="badge bg-secondary text-white">${a.status}</span>
                </c:otherwise>
              </c:choose>
            </td>
              <form action="${pageContext.request.contextPath}/recruiter/changeStatus" method="post" style="display:inline;">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                <input type="hidden" name="applicationId" value="${a.jobId}"> <!-- use jobId as key for now -->
                <select name="newStatus" class="form-select form-select-sm d-inline w-auto"
                        onchange="this.form.submit()">
                  <option value="APPLIED"     ${a.status=='APPLIED' ? 'selected' : ''}>Applied</option>
                  <option value="SHORTLISTED" ${a.status=='SHORTLISTED' ? 'selected' : ''}>Shortlisted</option>
                  <option value="REJECTED"    ${a.status=='REJECTED' ? 'selected' : ''}>Rejected</option>
                  <option value="HIRED"       ${a.status=='HIRED' ? 'selected' : ''}>Hired</option>
                </select>
              </form>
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