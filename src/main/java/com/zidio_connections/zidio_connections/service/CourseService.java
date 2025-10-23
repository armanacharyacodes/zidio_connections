package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.CourseDTO;
import com.zidio_connections.zidio_connections.entity.Course;
import com.zidio_connections.zidio_connections.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;

    @Transactional
    public CourseDTO addCourse(CourseDTO dto, Long adminId) {
        Course course = Course.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .adminId(adminId)
                .active(dto.getActive() != null ? dto.getActive() : true)
                .build();
        course = courseRepository.save(course);
        return toDTO(course);
    }

    public List<CourseDTO> findActiveCourses() {
        return courseRepository.findByActiveTrue()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deactivateCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setActive(false);
        courseRepository.save(course); // optional – managed entity
    }

    @Transactional
    public void activateCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setActive(true);
        courseRepository.save(course);
    }

    private CourseDTO toDTO(Course c) {
        return CourseDTO.builder()
                .id(c.getId())
                .title(c.getTitle())
                .description(c.getDescription())
                .category(c.getCategory())
                .adminId(c.getAdminId())
                .createdAt(c.getCreatedAt())
                .active(c.getActive())
                .build();
    }
}