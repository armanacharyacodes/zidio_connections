package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final AuthService authService;

    @GetMapping("/chooseRole")
    public String chooseRolePage() {
        return "chooseRole"; // /WEB-INF/views/chooseRole.jsp
    }

    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "loginAdmin";   // /WEB-INF/views/loginAdmin.jsp
    }

    @GetMapping("/jobseeker/login")
    public String jobseekerLoginPage() {
        return "jobSeekerLogin";   // /WEB-INF/views/jobSeekerLogin.jsp
    }

    @GetMapping("/recruiter/login")
    public String recruiterLoginPage() {
        return "recruiterLogin";   // /WEB-INF/views/recruiterLogin.jsp
    }

    @GetMapping("/admin/logout")
    public RedirectView adminLogout(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        String token = (bearer != null && bearer.startsWith("Bearer "))
                ? bearer.substring(7) : null;

        authService.logout(token);               // blacklist & clear context
        return new RedirectView("/admin/login?logout");  // <-- new target
    }

    @GetMapping("/jobseeker/logout")
    public RedirectView jobSeekerLogout(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        String token = (bearer != null && bearer.startsWith("Bearer "))
                ? bearer.substring(7) : null;
        authService.logout(token);                     // blacklist JTI
        SecurityContextHolder.clearContext();
        return new RedirectView("/jobseeker/login?logout");   // 302 redirect
    }

    @GetMapping("/recruiter/logout")
    public RedirectView recruiterLogout(HttpServletRequest request) {
        String bearer = request.getHeader("Authorization");
        String token = (bearer != null && bearer.startsWith("Bearer "))
                ? bearer.substring(7) : null;
        authService.logout(token);                     // blacklist JTI
        SecurityContextHolder.clearContext();
        return new RedirectView("/recruiter/login?logout");   // 302 redirect
    }

    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        return (header != null && header.startsWith("Bearer "))
                ? header.substring(7)
                : null;
    }

}
