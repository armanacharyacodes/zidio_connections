package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OneShotRegisterDTO {

    /* --------- common user fields --------- */
    @NotBlank
    private String userName;
    @Email
    private String userEmail;
    @Size(min = 6)
    private String password;

    /* --------- role --------- */
    @NotNull
    private Role role;   // ADMIN / RECRUITER / JOBSEEKER

    /* --------- recruiter only --------- */
    private String companyName;
    private String companyLocation;
    private String contactNo;
    private String website;

    /* --------- job-seeker only --------- */
    private String universityName;
    private String educationStream;
    private Integer passOutYear;
    private String skills;
    private String resumeUrl;
    private String certificateJpg;
}