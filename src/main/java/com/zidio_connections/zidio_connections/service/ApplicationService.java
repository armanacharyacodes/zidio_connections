package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.ApplicationDTO;
import com.zidio_connections.zidio_connections.entity.Application;
import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.entity.Recruiter;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.repository.ApplicationRepository;
import com.zidio_connections.zidio_connections.repository.JobPostRepository;
import com.zidio_connections.zidio_connections.repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private RecruiterRepository recruiterRepository;

    @Autowired
    private JobPostRepository jobPostRepository;

    public void applyJob(ApplicationDTO dto) {
        Application app = new Application();
        app.setJobSeekerId(dto.getJobSeekerId());
        app.setRecruiterId(dto.getRecruiterId());
        app.setJobId(dto.getJobId());
        app.setAppliedDate(LocalDateTime.now());
        app.setStatus(ApplicationStatus.APPLIED);
        Recruiter recruiter = recruiterRepository.findById(dto.getRecruiterId())
                .orElseThrow(() -> new RuntimeException("Recruiter not found"));
        app.setRecruiterEmail(recruiter.getEmail());
        applicationRepository.save(app);
    }

    public void apply(Long jobSeekerId, Long jobId) {
        if (applicationRepository.existsByJobSeekerIdAndJobId(jobSeekerId, jobId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You have already applied for this job");
        }

        JobPost job = jobPostRepository.findById(jobId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Job not found"));

        ApplicationDTO dto = ApplicationDTO.builder()
                .jobSeekerId(jobSeekerId)
                .recruiterId(job.getRecruiterId())
                .jobId(jobId)
                .build();

        applyJob(dto);   // your existing helper
    }

    public List<ApplicationDTO> getByJobSeekerId(Long jobSeekerId) {
        return applicationRepository.findByJobSeekerId(jobSeekerId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<Application> findByJobseekerId(Long jobSeekerId) {
        return applicationRepository.findByJobSeekerId(jobSeekerId);
    }

    public List<ApplicationDTO> getByRecruiterId(Long recruiterId) {
        return applicationRepository.findByRecruiterId(recruiterId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public void updateApplicationStatus(Long id, ApplicationStatus status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        applicationRepository.save(application);
    }

    public Long getApplicationCountForDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        return applicationRepository.countByAppliedDate(date);
    }

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public List<ApplicationDTO> getAllApplication() {
        return applicationRepository.findAll()
                .stream()
                .map(app -> ApplicationDTO.builder()
                        .jobSeekerId(app.getJobSeekerId())
                        .recruiterId(app.getRecruiterId())
                        .jobId(app.getJobId())
                        .appliedDate(app.getAppliedDate())
                        .status(app.getStatus())
                        .build())
                .toList();
    }

    private ApplicationDTO mapToResponseDTO(Application app) {
        return new ApplicationDTO(
                app.getJobSeekerId(),
                app.getRecruiterId(),
                app.getJobId(),
                app.getRecruiterEmail(),
                app.getStatus(),
                app.getAppliedDate()
        );
    }
}