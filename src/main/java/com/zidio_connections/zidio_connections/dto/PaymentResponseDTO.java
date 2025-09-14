package com.zidio_connections.zidio_connections.dto;

import com.zidio_connections.zidio_connections.enums.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponseDTO {
    private String transactionId;
    private PaymentStatus status;
    private Double amount;
    private String currency;
}
