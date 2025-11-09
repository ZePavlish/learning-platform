package com.education.platform.services;

import com.education.platform.entities.*;
import com.education.platform.repositories.QuizRepository;
import com.education.platform.repositories.QuizSubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class QuizService {

    private final QuizRepository quizRepository;
    private final QuizSubmissionRepository quizSubmissionRepository;

    public QuizService(QuizRepository quizRepository,
                       QuizSubmissionRepository quizSubmissionRepository) {
        this.quizRepository = quizRepository;
        this.quizSubmissionRepository = quizSubmissionRepository;
    }

    public QuizSubmission takeQuiz(Long quizId, User student) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));

        // Проверяем, что студент еще не проходил тест
        if (quizSubmissionRepository.existsByQuizAndStudent(quiz, student)) {
            throw new IllegalArgumentException("Тест уже пройден");
        }

        QuizSubmission submission = new QuizSubmission(quiz, student);
        return quizSubmissionRepository.save(submission);
    }

    public QuizSubmission submitQuiz(Long submissionId, Integer score, Integer timeSpentMinutes) {
        QuizSubmission submission = quizSubmissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("Результат теста не найден"));

        submission.setScore(score);
        submission.setTimeSpentMinutes(timeSpentMinutes);

        return quizSubmissionRepository.save(submission);
    }

    public boolean isQuizPassed(QuizSubmission submission) {
        return submission.getScore() >= submission.getQuiz().getPassingScore();
    }

    public List<QuizSubmission> getQuizResults(Long quizId, User teacher) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new IllegalArgumentException("Тест не найден"));

        // Проверяем права доступа
        if (!quiz.getCourseModule().getCourse().getTeacher().getId().equals(teacher.getId())) {
            throw new IllegalArgumentException("Нет доступа к результатам этого теста");
        }

        return quizSubmissionRepository.findByQuiz(quiz);
    }
}