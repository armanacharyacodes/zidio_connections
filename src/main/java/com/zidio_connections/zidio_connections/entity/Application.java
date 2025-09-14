package com.zidio_connections.zidio_connections.entity;

import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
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
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="applications")
public class Application {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private Long jobSeekerId;
    private Long recruiterId;
    private Long jobId;

    @CreationTimestamp
    @Column(nullable = false)
    private LocalDateTime appliedDate;
    private String recruiterEmail;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;
}
