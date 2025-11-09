package com.education.platform.repositories;

import com.education.platform.entities.AnswerOption;
import com.education.platform.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Long> {
    List<AnswerOption> findByQuestion(Question question);
    List<AnswerOption> findByQuestionAndIsCorrectTrue(Question question);
}