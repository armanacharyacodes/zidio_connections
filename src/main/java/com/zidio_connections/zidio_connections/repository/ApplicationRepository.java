package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Application;
import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByJobSeekerId(Long id);
    List<Application> findByRecruiterId(Long id);
    List<Application> findByJobId(Long jobId);

    @Query(value = "SELECT COUNT(*) FROM applications a " +
            "WHERE CAST(a.applied_date AS DATE) = :date",
            nativeQuery = true)
    Long countByAppliedDate(@Param("date") LocalDate date);

    Long countByStatus(ApplicationStatus status);

    boolean existsByJobSeekerIdAndJobId(Long jobSeekerId, Long jobId);
}
