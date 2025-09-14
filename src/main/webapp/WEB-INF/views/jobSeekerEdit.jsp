<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Edit Job Seeker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width:600px">
    <h2 class="mb-4">Edit Job Seeker</h2>

    <form:form modelAttribute="jobSeeker"
               method="post"
               action="${pageContext.request.contextPath}/jobseeker/updateProfile">

        <!-- hidden fields needed by controller -->
        <input type="hidden" name="userId" value="${jobSeeker.user.id}"/>
        <input type="hidden" name="admin" value="true"/>

        <div class="mb-3">
            <label class="form-label">Full Name</label>
            <form:input path="jobseekerFullName" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <form:input path="jobseekerEmail" type="email" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">University</label>
            <form:input path="universityName" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Education Stream</label>
            <form:input path="educationStream" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Pass-out Year</label>
            <form:input path="passOutYear" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Skills (comma separated)</label>
            <form:textarea path="skills" class="form-control" rows="3"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Resume URL</label>
            <form:input path="resumeUrl" type="url" class="form-control"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Certificate URL</label>
            <form:input path="certificateJpg" type="url" class="form-control"/>
        </div>

        <button type="submit" class="btn btn-primary">Save changes</button>
        <a href="${pageContext.request.contextPath}/admin/manageJobSeekers" class="btn btn-secondary">Cancel</a>
    </form:form>
</div>
</body>
</html>