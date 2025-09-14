package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobStatusDTO {
    private Long totalJobs;
    private Long internship;
    private Long fullTime;
    private Long contractual;
    private Long partTime;
    private Long freelance;

}
