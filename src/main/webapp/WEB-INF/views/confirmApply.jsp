<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Confirm Application</title>
  <style>
    body {
      font-family: Arial;
      background: #f4f6f9;
      display: flex;
      align-items: center;
      justify-content: center;
      min-height: 100vh;
    }
    .card {
      background: #fff;
      padding: 30px;
      border-radius: 8px;
      box-shadow: 0 8px 30px rgba(0,0,0,.08);
      text-align: center;
      width: 380px;
    }
    h2 {
      margin: 0 0 10px;
      color: #333;
    }
    .sub {
      color: #666;
      font-size: 14px;
      margin-bottom: 20px;
    }
    .btn {
      display: inline-block;
      padding: 10px 25px;
      border: none;
      border-radius: 6px;
      font-weight: 600;
      cursor: pointer;
      margin: 8px;
    }
    .btn-primary {
      background: #2ecc71;
      color: #fff;
    }
    .btn-secondary {
      background: transparent;
      color: #3498db;
      border: 1px solid #3498db;
    }
  </style>
</head>
<body>
<div class="card">
  <h2>Confirm Application</h2>
  <p class="sub">You are about to apply for this job.</p>

  <form action="${pageContext.request.contextPath}/jobseeker/apply" method="post">
    <input type="hidden" name="jobId" value="${param.jobId}" />
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
    <button type="submit" class="btn btn-primary">Confirm Apply</button>
    <a class="btn btn-secondary" href="${pageContext.request.contextPath}/jobseeker/browseJobs">Cancel</a>
  </form>

</div>
</body>
</html>
