package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionResponseDTO {
    private Long id;
    private Long userId;
    private String planName;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Boolean active;
}
