package com.zidio_connections.zidio_connections.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailingRequestDTO {

    @NotEmpty(message = "At least one recipient is required")
    private List<
            @NotEmpty(message = "Email cannot be blank")
            @Email(message = "Invalid email format")
                    String> to;

    private List<@Email(message = "Invalid CC email format") String> cc;
    private List<@Email(message = "Invalid BCC email format") String> bcc;

    @NotEmpty(message = "Subject is required")
    private String subject;

    @NotEmpty(message = "Body cannot be empty")
    private String body;

    private boolean html;

    private List<String> attachmentPaths;

    private Map<String, String> inlineImages;
}