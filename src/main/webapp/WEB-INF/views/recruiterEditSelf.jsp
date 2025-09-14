<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Edit My Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5" style="max-width:600px">
    <h2 class="mb-4">Edit My Profile</h2>

    <!-- Spring form -->
    <form:form modelAttribute="recruiter"
               method="post"
               action="${pageContext.request.contextPath}/recruiter/myProfile/update">

        <div class="mb-3">
            <label class="form-label">Name</label>
            <form:input path="recruiterName" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <form:input path="email" type="email" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Company</label>
            <form:input path="companyName" class="form-control" required="true"/>
        </div>

        <div class="mb-3">
            <label class="form-label">Contact No</label>
            <form:input path="contactNo" class="form-control" required="true"/>
        </div>

        <button type="submit" class="btn btn-primary">Save changes</button>
        <a href="${pageContext.request.contextPath}/recruiter/dashboard" class="btn btn-secondary">Cancel</a>
    </form:form>
</div>
</body>
</html>
