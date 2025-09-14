package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobSeekerId(Long id);
    List<Application> findByRecruiterId(Long id);
    List<Application> findByJobId(Long jobId);
}
