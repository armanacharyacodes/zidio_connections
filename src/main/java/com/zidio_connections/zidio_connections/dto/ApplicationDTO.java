package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationDTO {

    private Long jobSeekerId;
    private Long recruiterId;
    private Long jobId;
    private String recruiterEmail;
    private ApplicationStatus status;
    private LocalDateTime appliedDate;
}
