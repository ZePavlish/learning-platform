package com.education.platform.repositories;

import com.education.platform.entities.CourseModule;
import com.education.platform.entities.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Optional<Quiz> findByCourseModule(CourseModule courseModule);
}