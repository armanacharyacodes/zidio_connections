package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.JobPostDTO;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.enums.JobType;
import com.zidio_connections.zidio_connections.repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    private final JobPostRepository jobPostRepository;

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
        job.setPostedDate(LocalDateTime.now());
        job.setDeadlineDate(dto.getDeadlineDate());
        String recruiterEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        job.setCreatedBy(recruiterEmail);

        return jobPostRepository.save(job);
    }

    public JobPost updateJob(Long jobId, JobPostDTO dto) {
        JobPost job = jobPostRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found with id: " + jobId));

        job.setJobTitle(dto.getJobTitle());
        job.setJobDescription(dto.getJobDescription());
        job.setCompanyName(dto.getCompanyName());
        job.setJobLocation(dto.getJobLocation());
        job.setRemote(dto.isRemote());
        job.setJobType(dto.getJobType());
        job.setPostedDate(dto.getPostedDate());
        job.setDeadlineDate(dto.getDeadlineDate());

        return jobPostRepository.save(job);
    }

    // JobPostService
    public List<JobPost> findAllActiveAndNonExpired() {
        return jobPostRepository.findByActiveTrueAndDeadlineDateAfter(LocalDateTime.now());
    }

    public List<JobPost> getAllJob() {
        return jobPostRepository.findAll();
    }

    public List<JobPost> getJobByRecruiter(Long recruiterId) {
        return jobPostRepository.findByRecruiterId(recruiterId);
    }

    public List<JobPost> getJobByJobTitle(String jobTitle) {
        return jobPostRepository.findByJobTitleContainingIgnoreCase(jobTitle);
    }

    public List<JobPost> getJobByJobType(JobType jobType) {
        return jobPostRepository.findByJobType(jobType);
    }

    public List<JobPost> searchJobByLocation(String jobLocation) {
        return jobPostRepository.findByJobLocationContainingIgnoreCase(jobLocation);
    }

    public List<JobPost> searchJobByCompanyName(String companyName) {
        return jobPostRepository.findByCompanyNameContainingIgnoreCase(companyName);
    }

    public JobPost searchJobByJobId(Long id) {
        return jobPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
    }

    public List<JobPost> getActiveJobsByDeadlineDate(LocalDate date) {
        List<JobPost> jobs = jobPostRepository.findActiveJobsByDeadlineDate(date);
        if (jobs.isEmpty()) {
            throw new RuntimeException("No active jobs found with deadline: " + date);
        }
        return jobs;
    }

    public List<JobPost> getActiveJobsByPostedDate(LocalDate date) {
        List<JobPost> jobs = jobPostRepository.findActiveJobsByPostedDate(date);
        if (jobs.isEmpty()) {
            throw new RuntimeException("No active jobs found posted on: " + date);
        }
        return jobs;
    }
}