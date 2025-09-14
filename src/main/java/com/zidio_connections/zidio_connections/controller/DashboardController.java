package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.ApplicationDTO;
import com.zidio_connections.zidio_connections.dto.JobSeekerDTO;
import com.zidio_connections.zidio_connections.dto.RecruiterDTO;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.entity.JobSeeker;
import com.zidio_connections.zidio_connections.entity.Recruiter;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.enums.Role;
import com.zidio_connections.zidio_connections.repository.ApplicationRepository;
import com.zidio_connections.zidio_connections.repository.JobPostRepository;
import com.zidio_connections.zidio_connections.repository.JobSeekerRepository;
import com.zidio_connections.zidio_connections.repository.RecruiterRepository;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import com.zidio_connections.zidio_connections.security.UserPrincipal;
import com.zidio_connections.zidio_connections.service.ApplicationService;
import com.zidio_connections.zidio_connections.service.JobPostService;
import com.zidio_connections.zidio_connections.service.JobSeekerService;
import com.zidio_connections.zidio_connections.service.RecruiterService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final JobSeekerService jobSeekerService;
    private final RecruiterService recruiterService;
    private final JobPostService jobPostService;
    private final ApplicationService applicationService;

    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;
    private final RecruiterRepository recruiterRepository;
    private final JobSeekerRepository jobSeekerRepository;
    private final JobPostRepository jobPostRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("recruiterCount", recruiterRepository.count());
        model.addAttribute("jobseekerCount", jobSeekerRepository.count());
        model.addAttribute("jobPostCount", jobPostRepository.count());
        return "dashboard"; // /WEB-INF/views/dashboard.jsp
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("recruiterCount", userRepository.countByRole(Role.ROLE_RECRUITER));
        model.addAttribute("jobSeekerCount", userRepository.countByRole(Role.ROLE_APPLIER));
        model.addAttribute("adminCount", userRepository.countByRole(Role.ROLE_ADMIN));
        model.addAttribute("jobPostCount", jobPostRepository.count());
        model.addAttribute("applicationCount", applicationRepository.count());
        return "adminDashboard";   // /WEB-INF/views/adminDashboard.jsp
    }

    @GetMapping("/jobseeker/dashboard")
    public String jobSeekerDashboard(Model model) {
        model.addAttribute("jobPostCount", jobPostRepository.count());
        return "jobSeekerDashboard";   // /WEB-INF/views/jobSeekerDashboard.jsp
    }

    @GetMapping("/recruiter/dashboard")
    public String recruiterDashboard(Model model) {
        model.addAttribute("jobPostCount", jobPostRepository.count());
        model.addAttribute("applicationCount", applicationRepository.count());
        model.addAttribute("jobSeekerCount", jobSeekerRepository.count());
        return "recruiterDashboard";   // /WEB-INF/views/recruiterDashboard.jsp
    }

    @GetMapping("/jobseeker/browseJobs")
    public String browseJobsPage(Model model, Authentication auth, HttpSession session) {
        // store the authenticated principal in the session (only once, if not set already)
        if (session.getAttribute("principal") == null && auth != null) {
            session.setAttribute("principal", auth.getPrincipal());
        }

        List<JobPost> jobs = jobPostService.findAllActiveAndNonExpired();
        model.addAttribute("jobs", jobs);
        return "browseJobs";
    }

    @PostMapping("/jobseeker/apply")
    public String applyJob(@RequestParam Long jobId,
                           @AuthenticationPrincipal UserPrincipal principal,
                           HttpSession session) {

        if (principal == null) {                 // anonymous user
            // keep the applied jobIds in session
            @SuppressWarnings("unchecked")
            Set<Long> anonApps = (Set<Long>) session.getAttribute("ANON_APPLICATIONS");
            if (anonApps == null) {
                anonApps = new HashSet<>();
                session.setAttribute("ANON_APPLICATIONS", anonApps);
            }
            anonApps.add(jobId);                 // mark as applied
        } else {                                 // logged-in user
            applicationService.apply(principal.getId(), jobId);
        }
        return "redirect:/jobseeker/browseJobs?justApplied=" + jobId;
    }

    @GetMapping("/jobseeker/myApplications")
    public String myApps(@AuthenticationPrincipal UserPrincipal principal,
                         @RequestParam(value = "success", required = false) String success,
                         Model model) {

        List<ApplicationDTO> apps =
                (principal == null) ? List.of()
                        : applicationService.getByJobSeekerId(principal.getId());
        Set<Long> jobIds = apps.stream().map(ApplicationDTO::getJobId).collect(Collectors.toSet());
        Map<Long, JobPost> jobMap = jobPostRepository.findAllById(jobIds)
                .stream()
                .collect(Collectors.toMap(JobPost::getId, j -> j));

        model.addAttribute("applications", apps);
        model.addAttribute("jobMap", jobMap);
        model.addAttribute("success", success);
        return "jobSeekerApplications";
    }

    @GetMapping("/recruiter/applications")
    public String recruiterApps(@AuthenticationPrincipal UserPrincipal principal,
                                Model model) {

        List<ApplicationDTO> apps =
                (principal == null)
                        ? applicationService.getAllApplication()   // or whatever public list you want
                        : applicationService.getByRecruiterId(principal.getId());

        model.addAttribute("applications", apps);
        return "recruiterApplications";
    }

    @PostMapping("/recruiter/changeStatus")
    public String changeStatus(@RequestParam Long applicationId,   // this is the jobId you passed
                               @RequestParam String newStatus) {
        applicationService.updateApplicationStatus(applicationId,
                ApplicationStatus.valueOf(newStatus));
        return "redirect:/recruiter/applications?updated=" + applicationId; // flag with jobId
    }

//    @PutMapping("/recruiter/status/{id}/{status}")
//    public ResponseEntity<String> publicUpdateStatus(@PathVariable Long id,
//                                                     @PathVariable ApplicationStatus status) {
//        applicationService.updateApplicationStatus(id, status);
//        return ResponseEntity.ok("Status updated");
//    }

    @GetMapping("/jobseeker/confirmApply")
    public String confirmApplyPage() {
        return "confirmApply";   // /WEB-INF/views/confirmApply.jsp
    }

    @ResponseBody
    public String test() {
        return "OK";
    }

    @GetMapping("/jobseeker/editProfile")
    public ModelAndView editJobSeeker(@RequestParam(value = "id", required = false) Long id,
                                      Authentication auth) {

        JobSeeker jobSeeker;
        if (id != null) {
            jobSeeker = jobSeekerService.findById(id);
            if (jobSeeker == null) {
                throw new RuntimeException("JobSeeker not found");
            }
        } else {
            Long userId = ((UserPrincipal) auth.getPrincipal()).getId();
            jobSeeker = jobSeekerService.getJobSeekerProfile(userId);
        }

        return new ModelAndView("jobSeekerEdit")
                .addObject("jobSeeker", jobSeeker);
    }

    @PostMapping("/jobseeker/updateProfile")
    public String updateJobSeeker(@ModelAttribute JobSeekerDTO dto,
                                  @RequestParam(value = "admin", required = false) boolean admin,
                                  Authentication auth) {

        Long targetUserId = admin ? dto.getUserId()               // admin list passed it in hidden field
                : ((UserPrincipal) auth.getPrincipal()).getId();

        jobSeekerService.createOrUpdateJobSeekerProfile(targetUserId, dto);

        return admin ? "redirect:/admin/manageJobSeekers?success"
                : "redirect:/jobseeker/editProfile?success";
    }

    @GetMapping("/admin/jobPosts/all")
    public String allJobs(Model model) {
        model.addAttribute("jobPosts", jobPostService.getAllJob());
        return "adminDashJobPosts";          // -> /WEB-INF/views/adminDashJobPosts.jsp
    }

    @GetMapping("/admin/applications/all")
    public String allApplications(Model model) {
        model.addAttribute("applications", applicationService.getAllApplications());
        return "adminDashApplications";      // -> /WEB-INF/views/adminDashApplications.jsp
    }

    @GetMapping("/recruiter/myProfile")
    public ModelAndView editOwnRecruiterProfile(@AuthenticationPrincipal UserPrincipal principal) {
        if (principal == null) {          // anonymous user
            return new ModelAndView("redirect:/recruiter/login?pleaseLogin");
        }
        Recruiter recruiter = recruiterService.getByUserId(principal.getId());
        if (recruiter == null) {
            throw new RuntimeException("Recruiter profile not found");
        }
        return new ModelAndView("recruiterEditSelf")
                .addObject("recruiter", recruiter);
    }

    @PostMapping("/recruiter/myProfile/update")
    public String updateOwnRecruiterProfile(@ModelAttribute RecruiterDTO dto,
                                            @AuthenticationPrincipal UserPrincipal principal) {
        if (principal == null) {
            return "redirect:/recruiter/login?pleaseLogin";
        }
        recruiterService.createOrUpdateRecruiterProfile(principal.getId(), dto);
        return "redirect:/recruiter/myProfile?success";
    }

    @GetMapping("/jobseeker/myProfile")
    public ModelAndView editOwnJobSeekerProfile(Authentication auth) {
        Long userId = ((UserPrincipal) auth.getPrincipal()).getId();
        JobSeeker jobSeeker = jobSeekerService.getJobSeekerProfile(userId);

        if (jobSeeker == null) {
            throw new RuntimeException("JobSeeker profile not found");
        }

        return new ModelAndView("jobSeekerEditSelf") // new JSP
                .addObject("jobSeeker", jobSeeker);
    }

    @PostMapping("/jobseeker/myProfile/update")
    public String updateOwnJobSeekerProfile(@ModelAttribute JobSeekerDTO dto,
                                            Authentication auth) {
        Long userId = ((UserPrincipal) auth.getPrincipal()).getId();
        jobSeekerService.createOrUpdateJobSeekerProfile(userId, dto);
        return "redirect:/jobseeker/myProfile?success";
    }


}
