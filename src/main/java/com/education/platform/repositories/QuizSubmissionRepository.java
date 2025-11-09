package com.education.platform.repositories;

import com.education.platform.entities.Quiz;
import com.education.platform.entities.QuizSubmission;
import com.education.platform.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
    List<QuizSubmission> findByQuiz(Quiz quiz);
    List<QuizSubmission> findByStudent(User student);
    Optional<QuizSubmission> findByQuizAndStudent(Quiz quiz, User student);
    boolean existsByQuizAndStudent(Quiz quiz, User student);
}