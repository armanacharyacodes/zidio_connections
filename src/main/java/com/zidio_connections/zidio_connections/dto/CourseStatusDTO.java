package com.zidio_connections.zidio_connections.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseStatusDTO {
    private Integer activeCourse;
    private Integer inactiveCourse;
    private Integer totalCourse;
}
