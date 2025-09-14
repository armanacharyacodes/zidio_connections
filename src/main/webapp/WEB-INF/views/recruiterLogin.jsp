<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8"/>
    <title>Recruiter Login - Zidio</title>
    <meta name="viewport" content="width=device-width, initial-scale=1"/>
    <style>
        body{font-family:Arial,Helvetica,sans-serif;background:#f4f6f9;display:flex;align-items:center;justify-content:center;min-height:100vh;}
        .card{background:#fff;width:360px;padding:28px;border-radius:8px;box-shadow:0 8px 30px rgba(20,30,50,.08);text-align:center;}
        .brand{text-align:center;margin-bottom:18px;}
        h2{margin:0 0 8px;font-size:20px;color:#222;}
        .sub{color:#666;font-size:13px;margin-bottom:18px;text-align:center;}
        label{display:block;font-size:13px;color:#444;margin-bottom:6px;}
        input[type="email"],input[type="password"]{width:100%;padding:10px 12px;border:1px solid #dcdfe6;border-radius:6px;box-sizing:border-box;margin-bottom:14px;font-size:14px;}
        .btn{display:inline-block;width:100%;text-align:center;padding:10px 12px;border-radius:6px;text-decoration:none;font-weight:600;cursor:pointer;border:none;}
        .btn-primary{background:#3498db;color:#fff;}
        .btn-secondary{background:transparent;color:#3498db;border:1px solid #3498db;margin-top:8px;}
        .actions{margin-top:12px;}
        .error{margin:10px 0 0;color:#b00020;background:#fdecea;padding:10px;border-radius:6px;font-size:13px;display:none;}
        .links{margin-top:10px;text-align:center;font-size:13px;color:#555;}
        .links a{color:#3498db;text-decoration:none;margin:0 6px;}
    </style>
</head>
<body>
<div class="card" role="main">
    <div class="brand">
        <h2>Zidio - Recruiter Sign in</h2>
        <div class="sub">Enter your credentials</div>
    </div>

    <c:if test="${param.logout != null}">
        <div style="color:#388e3c;background:#e8f5e9;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px;">
            ✔ You have been logged out successfully.
        </div>
    </c:if>

    <form id="recLoginForm">
        <label for="email">Email</label>
        <input id="email" name="email" type="email" placeholder="you@example.com" required autofocus/>

        <label for="password">Password</label>
        <input id="password" name="password" type="password" placeholder="Your password" required/>

        <div id="errorMsg" class="error" role="alert">Incorrect credentials</div>

        <div class="actions">
            <button id="btnLogin" type="submit" class="btn btn-primary">Login as Recruiter</button>
        </div>

        <div class="links">
            <a href="<c:url value='/chooseRole'/>">Back to roles</a>
        </div>
    </form>
</div>

<script>
    (function(){
        const form     = document.getElementById('recLoginForm');
        const errorDiv = document.getElementById('errorMsg');
        const loginApi = '${pageContext.request.contextPath}/api/auth/loginRecruiter';
        const dashPath = '${pageContext.request.contextPath}/recruiter/dashboard';

        function showError(msg){
            errorDiv.textContent = msg || 'Incorrect credentials';
            errorDiv.style.display = 'block';
        }
        function hideError(){
            errorDiv.style.display = 'none';
        }

        form.addEventListener('submit', async function(e){
            e.preventDefault();
            hideError();

            const email    = document.getElementById('email').value.trim();
            const password = document.getElementById('password').value;

            if(!email || !password){
                showError('Please provide both email and password.');
                return;
            }

            try {
                const resp = await fetch(loginApi, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ email, password })
                });

                if (!resp.ok) {
                    if (resp.status === 401 || resp.status === 400) {
                        showError('Incorrect recruiter credentials');
                        return;
                    }
                    const txt = await resp.text().catch(()=>'Login failed');
                    showError(txt || 'Login failed');
                    return;
                }

                const data = await resp.json();
                let token = data.token || data.accessToken || data.jwt || data.idToken;
                const authHeader = resp.headers.get('Authorization') || resp.headers.get('authorization');
                if(authHeader) token = authHeader;
                if (token) {
                    if (!/^Bearer\s+/i.test(token)) token = 'Bearer ' + token;
                    localStorage.setItem('authToken', token);
                    localStorage.setItem('userId', data.userId);
                }
                window.location.href = '${pageContext.request.contextPath}/recruiter/dashboard';

            } catch (err) {
                console.error('Recruiter login error', err);
                showError('Network or server error. Try again.');
            }
        });
    })();
</script>
</body>
</html>