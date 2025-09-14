package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserStatusDTO {
    private Long totalJobSeekers;
    private Long totalRecruiters;
    private Long totalJobs;
    private Long totalApplications;
    private Long totalBlockedUsers;

}