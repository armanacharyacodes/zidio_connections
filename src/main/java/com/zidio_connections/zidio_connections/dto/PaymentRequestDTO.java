package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDTO {

    private Long userId;
    private Long planId;
    private Double amount;
    private String currency;
    private PaymentType paymentType;
}
