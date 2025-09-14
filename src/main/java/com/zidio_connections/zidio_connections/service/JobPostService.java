package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.JobPostDTO;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.enums.JobType;
import com.zidio_connections.zidio_connections.repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepo;

    @Transactional
    public JobPost createJob(Long recruiterId, JobPostDTO dto) {
        JobPost job = new JobPost();
        job.setRecruiterId(recruiterId);
        job.setCompanyName(dto.getCompanyName());
        job.setJobTitle(dto.getJobTitle());
        job.setJobDescription(dto.getJobDescription());
        job.setJobType(dto.getJobType());
        job.setJobLocation(dto.getJobLocation());
        job.setRemote(dto.isRemote());
        job.setPostedDate(LocalDateTime.now());     // <- auto stamp
        job.setDeadlineDate(dto.getDeadlineDate());
        return jobPostRepo.save(job);
    }

    public List<JobPost> getAllJob() { return jobPostRepo.findAll(); }

    public List<JobPost> getJobByRecruiter(Long recruiterId) {
        return jobPostRepo.findByRecruiterId(recruiterId);
    }

    public List<JobPost> getJobByJobTitle(String jobTitle) {
        return jobPostRepo.findByJobTitleContainingIgnoreCase(jobTitle);
    }

    public List<JobPost> getJobByJobType(JobType jobType) {
        return jobPostRepo.findByJobType(jobType);
    }

    public List<JobPost> searchJobByLocation(String jobLocation) {
        return jobPostRepo.findByJobLocationContainingIgnoreCase(jobLocation);
    }

    public List<JobPost> searchJobByCompanyName(String companyName) {
        return jobPostRepo.findByCompanyNameContainingIgnoreCase(companyName);
    }

    public JobPost searchJobByJobId(Long id) {
        return jobPostRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }
}