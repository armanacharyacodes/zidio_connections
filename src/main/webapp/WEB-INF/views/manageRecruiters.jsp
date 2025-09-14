<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Manage Recruiters</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <style>
        body{background:#f7f9fc;font-family:-apple-system,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif;}
        .table-box{background:#fff;border-radius:10px;box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);padding:25px;margin:40px auto;max-width:1140px;}
        .table-box h4{margin-bottom:20px;font-weight:600;color:#2c3e50;}
        .table thead th{background:#eaecf4;color:#2c3e50;font-weight:600;border:0;}
        .btn-icon{padding:6px 9px;font-size:14px;}
        .btn-edit{color:#4e73df;border:1px solid #4e73df;}
        .btn-delete{color:#e74a3b;border:1px solid #e74a3b;}
    </style>
</head>
<body>

<div class="table-box">
    <h4>Recruiters List</h4>

    <!-- success banner after edit -->
    <c:if test="${param.success != null}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            Recruiter updated successfully!
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <div class="table-responsive">
        <table class="table table-hover align-middle text-center">
            <thead>
                <tr>
                    <th>ID</th><th>Name</th><th>Email</th><th>Company</th><th>Contact</th><th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="r" items="${recruiters}">
                    <tr>
                        <td>${r.id}</td>
                        <td>${r.recruiterName}</td>
                        <td>${r.email}</td>
                        <td>${r.companyName}</td>
                        <td>${r.contactNo}</td>
                        <td>
                            <!-- EDIT -->
                            <a href="${pageContext.request.contextPath}/recruiter/editProfile?id=${r.id}&admin=true"
                               class="btn btn-sm btn-outline-primary btn-icon" title="Edit">
                               <i class="fa fa-pen"></i>
                            </a>

                            <!-- DELETE -->
                            <a href="${pageContext.request.contextPath}/admin/recruiters/delete/${r.id}"
                               class="btn btn-icon btn-delete ms-1"
                               title="Delete"
                               onclick="return confirm('Are you sure you want to delete this recruiter?');">
                                <i class="fa-solid fa-trash"></i>
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="mt-3">
        <a href="/admin/manageUsers" class="btn btn-secondary">
            <i class="fa-solid fa-arrow-left-long"></i> Back
        </a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>