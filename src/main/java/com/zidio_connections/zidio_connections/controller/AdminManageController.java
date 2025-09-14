package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.entity.JobSeeker;
import com.zidio_connections.zidio_connections.entity.Recruiter;
import com.zidio_connections.zidio_connections.repository.JobSeekerRepository;
import com.zidio_connections.zidio_connections.repository.RecruiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AdminManageController {

    private final RecruiterRepository recruiterRepository;
    private final JobSeekerRepository jobSeekerRepository;

    @GetMapping("/admin/manageUsers")
    public String manageUsersPage() {
        return "manageUsers";
    }

    @GetMapping("/admin/manageRecruiters")
    public String manageRecruiters(Model model) {
        List<Recruiter> recruiters = recruiterRepository.findAll();
        model.addAttribute("recruiters", recruiters);
        return "manageRecruiters";
    }

    @GetMapping("/admin/manageJobSeekers")
    public String manageJobSeekers(Model model) {
        List<JobSeeker> jobSeekers = jobSeekerRepository.findAll();
        model.addAttribute("jobSeekers", jobSeekers);
        return "manageJobSeekers";
    }
}
