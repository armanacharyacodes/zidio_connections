package com.zidio_connections.zidio_connections.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseDTO {
    private Long id;

    @NotBlank(message = "Title is mandatory")
    @Size(max = 120, message = "Title max 120 characters")
    private String title;

    @Size(max = 2000, message = "Description max 2000 characters")
    private String description;

    @Size(max = 60, message = "Category max 60 characters")
    private String category;

    private Long adminId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    private Boolean active;
}
