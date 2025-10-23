package com.zidio_connections.zidio_connections.repository;

import com.zidio_connections.zidio_connections.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByActiveTrue();

    Long countByActiveTrue();
}
