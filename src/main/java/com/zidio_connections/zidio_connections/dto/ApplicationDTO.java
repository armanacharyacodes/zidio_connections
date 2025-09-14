package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationDTO {

    private Long jobSeekerId;
    private Long recruiterId;
    private Long jobId;
}
