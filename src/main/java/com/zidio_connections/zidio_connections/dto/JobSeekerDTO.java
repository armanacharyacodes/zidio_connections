package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobSeekerDTO {
    private Long id;

    private Long userId;
    private String jobseekerFullName;
    private String jobseekerEmail;
    private String universityName;
    private String educationStream;
    private String passOutYear;
    private String skills;
    private String resumeUrl;
    private String certificateJpg;
}
