package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionStatusDTO {
    private Integer totalPayments;
    private Integer paidUsers;
    private Integer activePlans;
    private Double totalRevenue;
    private Double averageRevenuePerUSer;

}
