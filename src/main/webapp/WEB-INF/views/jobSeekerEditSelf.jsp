<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Job Seeker Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background:#f7f9fc; font-family: Arial, sans-serif; }
        .form-box {
            background:#fff; border-radius:10px;
            box-shadow:0 .15rem 1.75rem rgba(58,59,69,.05);
            padding:30px; margin:50px auto; max-width:600px;
        }
        h3 { color:#2c3e50; font-weight:600; margin-bottom:20px; }
        label { font-weight:500; margin-top:10px; }
        .btn-primary { background:#3498db; border-color:#3498db; }
        .btn-primary:hover { background:#2980b9; border-color:#2980b9; }
    </style>
</head>
<body>

<div class="container">
    <div class="form-box">
        <h3>Edit Job Seeker Profile</h3>

        <!-- success banner -->
        <c:if test="${param.success != null}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                Profile updated successfully!
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- dynamic form action -->
        <form action="${admin ? pageContext.request.contextPath+'/admin/jobseekers/update'
                              : pageContext.request.contextPath+'/jobseeker/myProfile/update'}"
              method="post">

            <!-- Only for admin editing -->
            <c:if test="${admin}">
                <input type="hidden" name="userId" value="${jobSeeker.userId}" />
            </c:if>

            <div class="mb-3">
                <label for="fullName" class="form-label">Full Name</label>
                <input type="text" id="fullName" name="fullName"
                       class="form-control" value="${jobSeeker.fullName}" required>
            </div>

            <div class="mb-3">
                <label for="email" class="form-label">Email</label>
                <input type="email" id="email" name="email"
                       class="form-control" value="${jobSeeker.email}" required>
            </div>

            <div class="mb-3">
                <label for="contactNo" class="form-label">Contact Number</label>
                <input type="text" id="contactNo" name="contactNo"
                       class="form-control" value="${jobSeeker.contactNo}" required>
            </div>

            <div class="mb-3">
                <label for="skills" class="form-label">Skills</label>
                <input type="text" id="skills" name="skills"
                       class="form-control" value="${jobSeeker.skills}">
            </div>

            <div class="d-flex justify-content-between mt-4">
                <a href="${admin ? pageContext.request.contextPath+'/admin/manageJobSeekers'
                                 : pageContext.request.contextPath+'/jobseeker/dashboard'}"
                   class="btn btn-secondary">
                    Cancel
                </a>
                <button type="submit" class="btn btn-primary">Save Changes</button>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
