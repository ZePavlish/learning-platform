package com.education.platform.repositories;

import com.education.platform.entities.CourseModule;
import com.education.platform.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByCourseModule(CourseModule courseModule);
    List<Lesson> findByCourseModuleOrderByOrderIndex(CourseModule courseModule);
}