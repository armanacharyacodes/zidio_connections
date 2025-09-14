<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Job-Seeker Registration</title>
  <meta charset="utf-8"/>
  <style>
    body{font-family:Arial,Helvetica,sans-serif;background:#f4f6f9;display:flex;align-items:center;justify-content:center;min-height:100vh;}
    .card{background:#fff;width:420px;padding:30px;border-radius:8px;box-shadow:0 8px 30px rgba(0,0,0,.08);}
    h2{margin:0 0 20px;text-align:center;color:#333;}
    label{display:block;font-size:13px;color:#444;margin:8px 0 4px;}
    input[type="text"],
    input[type="email"],
    input[type="number"],
    input[type="url"]{width:100%;padding:10px 12px;border:1px solid #dcdfe6;border-radius:6px;margin-bottom:10px;font-size:14px;}
    .btn{display:inline-block;width:100%;text-align:center;padding:12px;border:none;border-radius:6px;font-weight:600;cursor:pointer;font-size:15px;}
    .btn-primary{background:#2ecc71;color:#fff;}
    .btn-secondary{background:transparent;color:#2ecc71;border:1px solid #2ecc71;margin-top:8px;}
    .error{background:#fdecea;color:#b00020;padding:10px;border-radius:6px;margin-bottom:12px;font-size:13px;display:none;}
    .links{text-align:center;margin-top:12px;font-size:13px;}
  </style>
</head>
<body>
<div class="card">
  <h2>Create Job-Seeker Profile</h2>

  <div id="errorMsg" class="error"></div>

  <form id="registerForm">
    <!-- hidden userId filled from localStorage / session -->
    <input type="hidden" id="userId" name="userId"/>

    <label>Full Name</label>
    <input type="text" id="jobseekerFullName" required/>

    <label>Email</label>
    <input type="email" id="jobseekerEmail" required/>

    <label>University Name</label>
    <input type="text" id="universityName" required/>

    <label>Education Stream</label>
    <input type="text" id="educationStream" required/>

    <label>Pass-out Year</label>
    <input type="number" id="passOutYear" min="1980" max="2030" required/>

    <label>Skills (comma separated)</label>
    <input type="text" id="skills" placeholder="e.g. Java, Spring, React" required/>

    <label>Resume URL (Google Drive / pdf link)</label>
    <input type="url" id="resumeUrl" placeholder="https://drive.google.com/..."/>

    <label>Certificate Image URL</label>
    <input type="url" id="certificateJpg" placeholder="https://i.imgur.com/..."/>

    <button type="submit" class="btn btn-primary">Register</button>
    <button type="button" class="btn btn-secondary"
            onclick="window.location='${pageContext.request.contextPath}/register/role'">Back
    </button>
  </form>
</div>

<script>
  /* read logged-in user id from localStorage (set after login) */
  document.getElementById('userId').value = localStorage.getItem('userId') || '';

  const form = document.getElementById('registerForm');
  const error  = document.getElementById('errorMsg');

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    error.style.display='none';

    const payload = {
      jobseekerFullName : form.jobseekerFullName.value.trim(),
      jobseekerEmail    : form.jobseekerEmail.value.trim(),
      universityName    : form.universityName.value.trim(),
      educationStream   : form.educationStream.value.trim(),
      passOutYear       : form.passOutYear.value.trim(),
      skills            : form.skills.value.trim(),
      resumeUrl         : form.resumeUrl.value.trim(),
      certificateJpg    : form.certificateJpg.value.trim()
    };

    const userId = form.userId.value;
    if(!userId){ alert('User id missing – please log in again'); return; }

    try{
      const resp = await fetch(`${pageContext.request.contextPath}/api/jobseekers/createJobseekerProfile/${userId}`,{
        method : 'POST',
        headers: { 'Content-Type' : 'application/json',
                   'Authorization': localStorage.getItem('authToken') },
        body   : JSON.stringify(payload)
      });

      if(!resp.ok){
        const msg = await resp.text().catch(()=>'Registration failed');
        error.textContent = msg; error.style.display='block';
        return;
      }
      alert('Profile created successfully!');
      window.location = '${pageContext.request.contextPath}/jobseeker/dashboard'; // <-- your next page
    }catch(err){
      console.error(err);
      error.textContent = 'Network / server error'; error.style.display='block';
    }
  });
</script>
</body>
</html>