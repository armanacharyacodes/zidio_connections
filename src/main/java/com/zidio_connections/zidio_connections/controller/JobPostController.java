package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.JobPostDTO;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.enums.JobType;
import com.zidio_connections.zidio_connections.service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/jobPostCheck")
    public String jobPostCheck() {
        return "Job Post Controller";
    }
}