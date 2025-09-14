package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionPlanResponseDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String currency;
    private Integer durationDays;
}
