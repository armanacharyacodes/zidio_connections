package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.JobSeekerDTO;
import com.zidio_connections.zidio_connections.entity.JobSeeker;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.repository.JobSeekerRepository;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class JobSeekerService {

    @Autowired
    private JobSeekerRepository jobSeekerRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public JobSeeker createOrUpdateJobSeekerProfile(Long userId, JobSeekerDTO jobSeekerDTO) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (jobSeekerDTO == null) {
            throw new IllegalArgumentException("JobSeeker data cannot be null");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Optional<JobSeeker> existingJobSeeker = jobSeekerRepository.findByUser_Id(userId);

        JobSeeker jobSeeker;
        if (existingJobSeeker.isPresent()) {
            jobSeeker = existingJobSeeker.get();
            updateJobSeekerFields(jobSeeker, jobSeekerDTO);
        } else {
            jobSeeker = createNewJobSeeker(user, jobSeekerDTO);
        }

        return jobSeekerRepository.save(jobSeeker);
    }

    public JobSeeker getJobSeekerProfile(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        return jobSeekerRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("JobSeeker not found for user ID: " + userId));
    }

    private void updateJobSeekerFields(JobSeeker jobSeeker, JobSeekerDTO jobSeekerDTO) {
        jobSeeker.setJobseekerFullName(jobSeekerDTO.getJobseekerFullName());
        jobSeeker.setJobseekerEmail(jobSeekerDTO.getJobseekerEmail());
        jobSeeker.setUniversityName(jobSeekerDTO.getUniversityName());
        jobSeeker.setEducationStream(jobSeekerDTO.getEducationStream());
        jobSeeker.setPassOutYear(jobSeekerDTO.getPassOutYear());
        jobSeeker.setSkills(jobSeekerDTO.getSkills());
        jobSeeker.setResumeUrl(jobSeekerDTO.getResumeUrl());
        jobSeeker.setCertificateJpg(jobSeekerDTO.getCertificateJpg());
    }

    private JobSeeker createNewJobSeeker(User user, JobSeekerDTO jobSeekerDTO) {
        JobSeeker jobSeeker = new JobSeeker();
        jobSeeker.setUser(user);
        jobSeeker.setJobseekerFullName(jobSeekerDTO.getJobseekerFullName());
        jobSeeker.setJobseekerEmail(jobSeekerDTO.getJobseekerEmail());
        jobSeeker.setUniversityName(jobSeekerDTO.getUniversityName());
        jobSeeker.setEducationStream(jobSeekerDTO.getEducationStream());
        jobSeeker.setPassOutYear(jobSeekerDTO.getPassOutYear());
        jobSeeker.setSkills(jobSeekerDTO.getSkills());
        jobSeeker.setResumeUrl(jobSeekerDTO.getResumeUrl());
        jobSeeker.setCertificateJpg(jobSeekerDTO.getCertificateJpg());
        return jobSeeker;
    }

    public JobSeeker findById(Long jobSeekerId) {
        return jobSeekerRepository.findById(jobSeekerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public List<JobSeeker> getAllJobSeekers() {
        return jobSeekerRepository.findAll();
    }

    public void deleteJobSeeker(Long id) {
        jobSeekerRepository.deleteById(id);
    }
}
