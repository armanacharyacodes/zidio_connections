package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdminActionDTO {

    private Long userId;
    private Long targetUserId;
    private String action;
}
