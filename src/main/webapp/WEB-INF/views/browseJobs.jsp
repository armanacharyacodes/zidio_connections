<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Browse Jobs</title>
  <style>
    body{font-family:Arial,Helvetica,sans-serif;background:#f4f6f9;margin:0;padding:20px;}
    h2{text-align:center;color:#333;margin-bottom:25px;}
    table{width:90%;max-width:1000px;margin:0 auto;border-collapse:collapse;background:#fff;box-shadow:0 2px 8px rgba(0,0,0,.1);}
    th,td{padding:12px 15px;text-align:left;}
    th{background:#3498db;color:#fff;}
    tr:nth-child(even){background:#f1f1f1;}
    tr.table-success{background:#d1e7dd !important;}
    .badge.bg-success{background:#28a745;color:#fff;padding:4px 8px;border-radius:4px;font-size:12px;}
    .applyBtn{padding:6px 14px;background:#2ecc71;color:#fff;border:none;border-radius:4px;cursor:pointer;}
    .applyBtn:hover{opacity:.9;}
    .back{display:block;margin:20px auto;text-align:center;color:#3498db;text-decoration:none;}
  </style>
</head>
<body>

<h2>Active Job Posts</h2>

<%-- read the flag once --%>
<c:set var="justApplied" value="${param.justApplied}"/>

<table id="jobTable">
  <thead>
    <tr>
      <th>Title</th>
      <th>Company</th>
      <th>Location</th>
      <th>Type</th>
      <th>Deadline</th>
      <th>Action</th>
    </tr>
  </thead>
  <tbody>
    <c:forEach var="j" items="${jobs}">
      <c:choose>
        <%-- anonymous or just-applied row --%>
        <c:when test="${sessionScope.ANON_APPLICATIONS.contains(j.id) or j.id eq justApplied}">
          <tr class="table-success">
            <td>${j.jobTitle}</td>
            <td>${j.companyName}</td>
            <td>${j.remote ? 'Remote' : j.jobLocation}</td>
            <td>${j.jobType}</td>
            <td>${j.deadlineDate}</td>
            <td><span class="badge bg-success">APPLIED</span></td>
          </tr>
        </c:when>

        <%-- default row with Apply button --%>
        <c:otherwise>
          <tr>
            <td>${j.jobTitle}</td>
            <td>${j.companyName}</td>
            <td>${j.remote ? 'Remote' : j.jobLocation}</td>
            <td>${j.jobType}</td>
            <td>${j.deadlineDate}</td>
            <td>
              <form action="${pageContext.request.contextPath}/jobseeker/apply" method="post" style="display:inline;">
                <input type="hidden" name="jobId" value="${j.id}">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                <button type="submit" class="applyBtn">Apply</button>
              </form>
            </td>
          </tr>
        </c:otherwise>
      </c:choose>
    </c:forEach>
  </tbody>
</table>

<a class="back" href="${pageContext.request.contextPath}/jobseeker/dashboard">← Back to Dashboard</a>

</body>
</html>