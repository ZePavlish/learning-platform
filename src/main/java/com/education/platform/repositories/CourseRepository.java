package com.education.platform.repositories;

import com.education.platform.entities.Course;
import com.education.platform.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByTeacher(User teacher);
    List<Course> findByCategoryName(String categoryName);
    List<Course> findByIsPublishedTrue();
    boolean existsByTitleAndTeacher(String title, User teacher);
}