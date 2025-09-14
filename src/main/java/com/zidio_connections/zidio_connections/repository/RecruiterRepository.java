package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findByUser_Id(Long userId);

    Optional<Recruiter> findByEmail(String email);
}