package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.RecruiterDTO;
import com.zidio_connections.zidio_connections.entity.Recruiter;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.repository.RecruiterRepository;
import com.zidio_connections.zidio_connections.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public Recruiter createOrUpdateRecruiterProfile(Long userId, RecruiterDTO recruiterDTO) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (recruiterDTO == null) {
            throw new IllegalArgumentException("Recruiter data cannot be null");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Optional<Recruiter> existingRecruiter = recruiterRepository.findByUser_Id(userId);

        Recruiter recruiter;
        if (existingRecruiter.isPresent()) {
            recruiter = existingRecruiter.get();
            updateRecruiterFields(recruiter, recruiterDTO);
        } else {
            recruiter = createNewRecruiter(user, recruiterDTO);
        }

        return recruiterRepository.save(recruiter);
    }

    public Recruiter getByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        return recruiterRepository.findByUser_Id(userId)
                .orElseThrow(() -> new RuntimeException("Recruiter not found for user ID: " + userId));
    }

    private void updateRecruiterFields(Recruiter recruiter, RecruiterDTO recruiterDTO) {
        recruiter.setRecruiterName(recruiterDTO.getRecruiterName());
        recruiter.setEmail(recruiterDTO.getEmail());
        recruiter.setContactNo(recruiterDTO.getContactNo());
        recruiter.setCompanyName(recruiterDTO.getCompanyName());
        recruiter.setCompanyLocation(recruiterDTO.getCompanyLocation());
        recruiter.setWebsite(recruiterDTO.getWebsite());
    }

    private Recruiter createNewRecruiter(User user, RecruiterDTO recruiterDTO) {
        Recruiter recruiter = new Recruiter();
        recruiter.setUser(user);
        recruiter.setRecruiterName(recruiterDTO.getRecruiterName());
        recruiter.setEmail(recruiterDTO.getEmail());
        recruiter.setContactNo(recruiterDTO.getContactNo());
        recruiter.setCompanyName(recruiterDTO.getCompanyName());
        recruiter.setCompanyLocation(recruiterDTO.getCompanyLocation());
        recruiter.setWebsite(recruiterDTO.getWebsite());
        return recruiter;
    }

    public List<Recruiter> getAllRecruiters() {
        return recruiterRepository.findAll();
    }

    public void deleteRecruiter(Long id) {
        recruiterRepository.deleteById(id);
    }
}
