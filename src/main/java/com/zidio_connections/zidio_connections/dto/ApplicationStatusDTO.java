package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationStatusDTO {
    private Long pendingApplications;
    private Long acceptedApplications;
    private Long rejectedApplications;
}