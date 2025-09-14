package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.JobPost;
import com.zidio_connections.zidio_connections.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface JobPostRepository extends JpaRepository<JobPost, Long> {

    List<JobPost> findByRecruiterId(Long recruiterId);
    List<JobPost>findByJobType(JobType jobType);
    List<JobPost> findByJobTitleContainingIgnoreCase(String title);
    List<JobPost> findByJobLocationContainingIgnoreCase(String location);
    List<JobPost> findByCompanyNameContainingIgnoreCase(String companyName);

    @Query(value = "SELECT * FROM job_posts j " +
            "WHERE j.active = true AND CAST(j.deadline_date AS DATE) = :date",
            nativeQuery = true)
    List<JobPost> findActiveJobsByDeadlineDate(@Param("date") LocalDate date);

    // JobPostRepository
    List<JobPost> findByActiveTrueAndDeadlineDateAfter(LocalDateTime now);

    // Active jobs by posted date
    @Query(value = "SELECT * FROM job_posts j " +
            "WHERE j.active = true AND CAST(j.posted_date AS DATE) = :date",
            nativeQuery = true)
    List<JobPost> findActiveJobsByPostedDate(@Param("date") LocalDate date);

    Long countByJobType(JobType jobType);

    @Query("SELECT j FROM JobPost j " +
            "WHERE j.active = true " +
            "AND j.deadlineDate BETWEEN :start AND :end")
    List<JobPost> findActiveBetween(@Param("start") LocalDateTime start,
                                    @Param("end")   LocalDateTime end);
}
