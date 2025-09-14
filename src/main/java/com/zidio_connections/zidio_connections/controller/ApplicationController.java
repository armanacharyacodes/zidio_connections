package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.ApplicationDTO;
import com.zidio_connections.zidio_connections.entity.Application;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/apply")
    public ResponseEntity<String> apply(@RequestBody ApplicationDTO dto) {
        applicationService.applyJob(dto);
        return ResponseEntity.ok("Application submitted");
    }

    @GetMapping("/jobseeker/{jobSeekerId}")
    public ResponseEntity<List<ApplicationDTO>> getByJobSeekerId(@PathVariable Long jobSeekerId) {
        return ResponseEntity.ok(applicationService.getByJobSeekerId(jobSeekerId));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<ApplicationDTO>> getByRecruiterId(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(applicationService.getByRecruiterId(recruiterId));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationDTO>> getByJobId(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getByJobId(jobId));
    }

    @PutMapping("/status/{id}/{status}")
    public ResponseEntity<String> updateStatus(@PathVariable Long id,
                                               @PathVariable ApplicationStatus status) {
        applicationService.updateApplicationStatus(id, status);
        return ResponseEntity.ok("Status updated");
    }

    @GetMapping("/applicationCheck")
    public String applicationCheck() {
        return "Application Controller";
    }
}