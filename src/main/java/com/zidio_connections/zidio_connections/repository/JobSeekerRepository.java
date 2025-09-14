package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.JobSeeker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobSeekerRepository extends JpaRepository<JobSeeker, Long> {
    Optional<JobSeeker> findByUser_Id(Long userId);

//    @Query("SELECT j FROM JobSeeker j WHERE j.user.id = :userId")
//    Optional<JobSeeker> findByUserId(@Param("userId") Long userId);
}