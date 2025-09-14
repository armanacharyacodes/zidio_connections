package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.JobSeekerDTO;
import com.zidio_connections.zidio_connections.entity.JobSeeker;
import com.zidio_connections.zidio_connections.service.JobSeekerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/jobseekers")
public class JobSeekerController {

    @Autowired
    private JobSeekerService jobSeekerService;

    @PostMapping("/createJobseekerProfile/{userId}")
    @PreAuthorize("hasRole('ROLE_APPLIER')")
    public ResponseEntity<JobSeeker> createOrUpdateJobSeekerProfile(@PathVariable Long userId,
                                                                    @RequestBody JobSeekerDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobSeekerService.createOrUpdateJobSeekerProfile(userId, dto));
    }

    @GetMapping(value = "/getJobSeekerProfile/{userId}")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_ADMIN','ROLE_RECRUITER')")
    public ResponseEntity<?> getJobSeekerProfile(@PathVariable Long userId,
                                                 Authentication authentication) {
        System.out.println("Authenticated user: " + authentication.getName());
        System.out.println("Authorities: " + authentication.getAuthorities());

        try {
            JobSeeker jobSeeker = jobSeekerService.getJobSeekerProfile(userId);
            return ResponseEntity.ok(jobSeeker);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("JobSeeker not found with userId: " + userId);
        }
    }

    @GetMapping(value = "/getAllJobSeeker")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_ADMIN', 'ROLE_RECRUITER')")
    public ResponseEntity<List<JobSeeker>> getAllJobSeekers() {
        return ResponseEntity.ok(jobSeekerService.getAllJobSeekers());
    }

    @DeleteMapping("deleteJobSeeker/{id}")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_ADMIN')")
    public ResponseEntity<String> deleteJobSeeker(@PathVariable Long id) {
        jobSeekerService.deleteJobSeeker(id);
        return ResponseEntity.ok("JobSeeker deleted");
    }
}
