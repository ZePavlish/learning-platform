package com.education.platform.services;

import com.education.platform.exceptions.CourseNotFoundException;
import com.education.platform.exceptions.EnrollmentException;
import com.education.platform.entities.Course;
import com.education.platform.entities.Enrollment;
import com.education.platform.entities.User;
import com.education.platform.repositories.CourseRepository;
import com.education.platform.repositories.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enrollStudent(Long courseId, User student) {
        // Проверяем, что пользователь - студент
        if (!student.getRole().name().equals("STUDENT")) {
            throw new EnrollmentException("Только студенты могут записываться на курсы");
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Курс не найден"));

        // Проверяем, что курс опубликован
        if (!course.getIsPublished()) {
            throw new EnrollmentException("Нельзя записаться на неопубликованный курс");
        }

        // Проверяем, что студент еще не записан
        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new EnrollmentException("Студент уже записан на этот курс");
        }

        Enrollment enrollment = new Enrollment(student, course);
        return enrollmentRepository.save(enrollment);
    }

    public void completeCourse(Long enrollmentId, User student) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new EnrollmentException("Запись на курс не найдена"));

        // Проверяем, что студент - владелец записи
        if (!enrollment.getStudent().getId().equals(student.getId())) {
            throw new EnrollmentException("Только владелец записи может завершить курс");
        }

        enrollment.setStatus(com.education.platform.entities.EnrollmentStatus.COMPLETED);
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getStudentEnrollments(User student) {
        return enrollmentRepository.findByStudent(student);
    }
}