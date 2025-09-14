package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.JobPostDTO;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.enums.JobType;
import com.zidio_connections.zidio_connections.service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/jobPosts")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;

    @PostMapping("/post/{recruiterId}")
    public ResponseEntity<JobPost> postJob(@PathVariable Long recruiterId,
                                           @RequestBody JobPostDTO dto) {
        return ResponseEntity.ok(jobPostService.createJob(recruiterId, dto));
    }

    @PutMapping("/edit/{jobId}")
    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<?> editJob(@PathVariable Long jobId,
                                     @RequestBody JobPostDTO dto) {
        try {
            JobPost updatedJob = jobPostService.updateJob(jobId, dto);
            return ResponseEntity.ok(updatedJob);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/jobs")
    public List<JobPost> openJobs() {
        return jobPostService.findAllActiveAndNonExpired(); // your existing helper
    }

    @GetMapping("/all")
    public ResponseEntity<List<JobPost>> getAllJob() {
        return ResponseEntity.ok(jobPostService.getAllJob());
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<JobPost>> getByRecruiter(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(jobPostService.getJobByRecruiter(recruiterId));
    }

    @GetMapping("/search/title/{jobTitle}")
    public ResponseEntity<List<JobPost>> getByJobTitle(@PathVariable String jobTitle) {
        return ResponseEntity.ok(jobPostService.getJobByJobTitle(jobTitle));
    }

    @GetMapping("/search/type/{jobType}")
    public ResponseEntity<List<JobPost>> getByJobType(@PathVariable JobType jobType) {
        return ResponseEntity.ok(jobPostService.getJobByJobType(jobType));
    }

    @GetMapping("/search/company/{companyName}")
    public ResponseEntity<List<JobPost>> getByCompanyName(@PathVariable String companyName) {
        return ResponseEntity.ok(jobPostService.searchJobByCompanyName(companyName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getById(@PathVariable Long id) {
        return ResponseEntity.ok(jobPostService.searchJobByJobId(id));
    }

    @GetMapping("/active/byDeadlineDate")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<?> getActiveJobsByDeadlineDate(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        try {
            List<JobPost> jobs = jobPostService.getActiveJobsByDeadlineDate(date);
            return ResponseEntity.ok(jobs);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping("/active/byPostedDate")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<?> getActiveJobsByPostedDate(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        try {
            List<JobPost> jobs = jobPostService.getActiveJobsByPostedDate(date);
            return ResponseEntity.ok(jobs);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

}