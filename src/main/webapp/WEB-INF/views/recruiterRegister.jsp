<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Recruiter Registration</title>
  <meta charset="utf-8"/>
  <style>
    body{font-family:Arial,Helvetica,sans-serif;background:#f4f6f9;display:flex;align-items:center;justify-content:center;min-height:100vh;}
    .card{background:#fff;width:420px;padding:30px;border-radius:8px;box-shadow:0 8px 30px rgba(0,0,0,.08);}
    h2{margin:0 0 20px;text-align:center;color:#333;}
    label{display:block;font-size:13px;color:#444;margin:8px 0 4px;}
    input[type="text"],
    input[type="email"],
    input[type="tel"],
    input[type="url"]{width:100%;padding:10px 12px;border:1px solid #dcdfe6;border-radius:6px;margin-bottom:10px;font-size:14px;}
    .btn{display:inline-block;width:100%;text-align:center;padding:12px;border:none;border-radius:6px;font-weight:600;cursor:pointer;font-size:15px;}
    .btn-primary{background:#3498db;color:#fff;}
    .btn-secondary{background:transparent;color:#3498db;border:1px solid #3498db;margin-top:8px;}
    .error{background:#fdecea;color:#b00020;padding:10px;border-radius:6px;margin-bottom:12px;font-size:13px;display:none;}
    .links{text-align:center;margin-top:12px;font-size:13px;}
  </style>
</head>
<body>
<div class="card">
  <h2>Create Recruiter Profile</h2>

  <div id="errorMsg" class="error"></div>

  <form id="registerForm">
    <!-- hidden userId -->
    <input type="hidden" id="userId" name="userId"/>

    <label>Recruiter Name</label>
    <input type="text" id="recruiterName" required/>

    <label>Email</label>
    <input type="email" id="email" required/>

    <label>Contact Number</label>
    <input type="tel" id="contactNo" pattern="[0-9]{10,15}" required/>

    <label>Company Name</label>
    <input type="text" id="companyName" required/>

    <label>Company Location</label>
    <input type="text" id="companyLocation" required/>

    <label>Company Website (optional)</label>
    <input type="url" id="website" placeholder="https://example.com"/>

    <button type="submit" class="btn btn-primary">Register</button>
    <button type="button" class="btn btn-secondary"
            onclick="window.location='${pageContext.request.contextPath}/register/role'">Back
    </button>
  </form>
</div>

<script>
  document.getElementById('userId').value = localStorage.getItem('userId') || '';

  const form = document.getElementById('registerForm');
  const error  = document.getElementById('errorMsg');

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    error.style.display='none';

    const payload = {
      recruiterName   : form.recruiterName.value.trim(),
      email           : form.email.value.trim(),
      contactNo       : form.contactNo.value.trim(),
      companyName     : form.companyName.value.trim(),
      companyLocation : form.companyLocation.value.trim(),
      website         : form.website.value.trim()
    };

    const userId = form.userId.value;
    if(!userId){ alert('User id missing – please log in again'); return; }

    try{
      const resp = await fetch(`${pageContext.request.contextPath}/api/recruiters/createRecruiterProfile/${userId}`,{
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
      alert('Recruiter profile created successfully!');
      window.location = '${pageContext.request.contextPath}/recruiter/dashboard'; // <-- next page
    }catch(err){
      console.error(err);
      error.textContent = 'Network / server error'; error.style.display='block';
    }
  });
</script>
</body>
</html>