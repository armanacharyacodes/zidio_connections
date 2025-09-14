package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.ApplicationDTO;
import com.zidio_connections.zidio_connections.entity.Application;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.security.UserPrincipal;
import com.zidio_connections.zidio_connections.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PreAuthorize("hasRole('ROLE_APPLIER')")
    @PostMapping("/jobseekers/apply")
    public ResponseEntity<?> apply(@RequestBody Map<String, Long> dto,
                                   @AuthenticationPrincipal UserPrincipal principal) {
        applicationService.apply(principal.getId(), dto.get("jobId"));
        return ResponseEntity.ok().build();
    }

    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_ADMIN')")
    @GetMapping("/jobseeker/{jobSeekerId}")
    public ResponseEntity<List<ApplicationDTO>> getByJobSeekerId(@PathVariable Long jobSeekerId) {
        return ResponseEntity.ok(applicationService.getByJobSeekerId(jobSeekerId));
    }

    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<ApplicationDTO>> getByRecruiterId(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(applicationService.getByRecruiterId(recruiterId));
    }

    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationDTO>> getByJobId(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getByJobId(jobId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Application>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @PreAuthorize("hasAnyRole('ROLE_RECRUITER','ROLE_ADMIN')")
    @PutMapping("/status/{id}/{status}")
    public ResponseEntity<String> updateStatus(@PathVariable Long id,
                                               @PathVariable ApplicationStatus status) {
        applicationService.updateApplicationStatus(id, status);
        return ResponseEntity.ok("Status updated");
    }

    @GetMapping("/count/byAppliedDate")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<String> countByAppliedDate(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        Long count = applicationService.getApplicationCountForDate(date);
        String message = "Applications counts on date " + date + " is : " + count;
        return ResponseEntity.ok(message);
    }
}