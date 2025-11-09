package com.education.platform.repositories;

import com.education.platform.entities.Course;
import com.education.platform.entities.CourseModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseModuleRepository extends JpaRepository<CourseModule, Long> {
    List<CourseModule> findByCourse(Course course);
    List<CourseModule> findByCourseOrderByOrderIndex(Course course);
}