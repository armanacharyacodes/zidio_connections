package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.ApplicationStatusDTO;
import com.zidio_connections.zidio_connections.dto.CourseStatusDTO;
import com.zidio_connections.zidio_connections.dto.JobStatusDTO;
import com.zidio_connections.zidio_connections.dto.SubscriptionStatusDTO;
import com.zidio_connections.zidio_connections.dto.UserStatusDTO;
import com.zidio_connections.zidio_connections.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/userStatus")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<UserStatusDTO> getUserStatus() {
        return ResponseEntity.ok(analyticsService.fetchUserStatus());
    }

    @GetMapping("/jobStatus")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<JobStatusDTO> getJobStatus() {
        return ResponseEntity.ok(analyticsService.fetchJobStatus());
    }

    @GetMapping("/applicationStatus")
    @PreAuthorize("hasAnyRole('ROLE_APPLIER','ROLE_RECRUITER','ROLE_ADMIN')")
    public ResponseEntity<ApplicationStatusDTO> getApplicationStatus() {
        return ResponseEntity.ok(analyticsService.fetchApplicationStatus());
    }

    @GetMapping("/courseStatus")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<CourseStatusDTO> getCourseStatus() {
        return ResponseEntity.ok(analyticsService.fetchCourseStatusDTO());
    }

    @GetMapping("/subscriptionStatus")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<SubscriptionStatusDTO> getSubscriptionStatus() {
        return ResponseEntity.ok(analyticsService.fetchSubscriptionStatus());
    }
}