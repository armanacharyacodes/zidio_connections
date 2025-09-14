package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.JobType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobPostDTO {

    private String jobTitle;
    private String jobDescription;
    private String companyName;
    private String jobLocation;
    private boolean remote;
    private JobType jobType;
    private LocalDateTime postedDate;
    private LocalDateTime deadlineDate;
}