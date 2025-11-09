package com.education.platform.services;

import com.education.platform.entities.Assignment;
import com.education.platform.entities.Submission;
import com.education.platform.entities.User;
import com.education.platform.repositories.AssignmentRepository;
import com.education.platform.repositories.SubmissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;

    public AssignmentService(AssignmentRepository assignmentRepository,
                             SubmissionRepository submissionRepository) {
        this.assignmentRepository = assignmentRepository;
        this.submissionRepository = submissionRepository;
    }

    public Submission submitAssignment(Long assignmentId, String content, User student) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new IllegalArgumentException("Задание не найдено"));

        // Проверяем дедлайн
        if (assignment.getDueDate() != null && LocalDateTime.now().isAfter(assignment.getDueDate())) {
            throw new IllegalArgumentException("Срок сдачи задания истек");
        }

        // Проверяем, что студент еще не отправлял решение
        if (submissionRepository.existsByAssignmentAndStudent(assignment, student)) {
            throw new IllegalArgumentException("Решение уже отправлено");
        }

        Submission submission = new Submission(content, assignment, student);
        return submissionRepository.save(submission);
    }

    public Submission gradeSubmission(Long submissionId, Integer score, String feedback, User teacher) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new IllegalArgumentException("Решение не найдено"));

        // Проверяем, что пользователь - преподаватель курса
        if (!submission.getAssignment().getLesson().getCourseModule().getCourse()
                .getTeacher().getId().equals(teacher.getId())) {
            throw new IllegalArgumentException("Только преподаватель курса может оценивать задания");
        }

        submission.setScore(score);
        submission.setFeedback(feedback);
        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsForAssignment(Long assignmentId, User teacher) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new IllegalArgumentException("Задание не найдено"));

        // Проверяем права доступа
        if (!assignment.getLesson().getCourseModule().getCourse()
                .getTeacher().getId().equals(teacher.getId())) {
            throw new IllegalArgumentException("Нет доступа к решениям этого задания");
        }

        return submissionRepository.findByAssignment(assignment);
    }
}