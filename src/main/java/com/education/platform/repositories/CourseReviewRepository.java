package com.education.platform.repositories;

import com.education.platform.entities.Course;
import com.education.platform.entities.CourseReview;
import com.education.platform.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
    List<CourseReview> findByCourse(Course course);
    List<CourseReview> findByStudent(User student);
    Optional<CourseReview> findByCourseAndStudent(Course course, User student);
    boolean existsByCourseAndStudent(Course course, User student);
}