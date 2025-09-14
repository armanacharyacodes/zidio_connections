package com.zidio_connections.zidio_connections.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RegisterController {

    @GetMapping("/registerRole")
    public String registerRole() {
        return "registerRole"; // /WEB-INF/views/registerRole.jsp
    }

    @GetMapping("jobseeker/register")
    public String jobSeekerRegisterPage() {
        return "jobSeekerRegister";   // /WEB-INF/views/jobSeekerRegister.jsp
    }

    @GetMapping("recruiter/register")
    public String recruiterRegisterPage() {
        return "recruiterRegister";   // /WEB-INF/views/jobSeekerRegister.jsp
    }
}
