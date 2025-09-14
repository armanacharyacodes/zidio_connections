package com.zidio_connections.zidio_connections.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailingRequestDTO {
    @Email(message = "Invalid e-mail format")
    @NotBlank
    private String to;

    private String subject;
    private String body;
}
