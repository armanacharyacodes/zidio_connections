package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecruiterDTO {

    private Long userId;
    private String recruiterName;
    private String email;
    private String contactNo;
    private String companyName;
    private String companyLocation;
    private String website;
}
