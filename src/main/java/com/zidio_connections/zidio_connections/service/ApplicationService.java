package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.ApplicationDTO;
import com.zidio_connections.zidio_connections.entity.Application;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import com.zidio_connections.zidio_connections.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public void applyJob(ApplicationDTO dto) {
        Application app = new Application();
        app.setJobSeekerId(dto.getJobSeekerId());
        app.setRecruiterId(dto.getRecruiterId());
        app.setJobId(dto.getJobId());
        app.setAppliedDate(LocalDateTime.now());
        app.setStatus(ApplicationStatus.APPLIED);
        applicationRepository.save(app);
    }

    public List<ApplicationDTO> getByJobSeekerId(Long jobSeekerId) {
        return applicationRepository.findByJobSeekerId(jobSeekerId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getByRecruiterId(Long recruiterId) {
        return applicationRepository.findByRecruiterId(recruiterId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void updateApplicationStatus(Long id, ApplicationStatus status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        applicationRepository.save(application);
    }

    private ApplicationDTO mapToDTO(Application app) {
        return new ApplicationDTO(app.getJobSeekerId(), app.getRecruiterId(), app.getJobId());
    }
}