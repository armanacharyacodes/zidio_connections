package com.zidio_connections.zidio_connections.entity;

import com.zidio_connections.zidio_connections.enums.JobType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long recruiterId;

    private String jobTitle;
    private String jobDescription;
    private String companyName;
    private String jobLocation;

    @Column(nullable = false)
    private boolean remote;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType jobType;

    private LocalDateTime postedDate;
    private LocalDateTime deadlineDate;

    @Column(nullable = false, length = 255)
    private String createdBy;
    private Boolean active = true;
}