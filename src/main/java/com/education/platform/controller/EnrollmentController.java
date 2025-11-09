package com.education.platform.controller;

import com.education.platform.entities.Enrollment;
import com.education.platform.entities.User;
import com.education.platform.services.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Enrollment>> getStudentEnrollments(@PathVariable Long studentId) {
        try {
            User student = new User(); // Заглушка
            student.setId(studentId);
            student.setRole(com.education.platform.entities.Role.STUDENT);

            List<Enrollment> enrollments = enrollmentService.getStudentEnrollments(student);
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{enrollmentId}/complete")
    public ResponseEntity<String> completeCourse(@PathVariable Long enrollmentId,
                                                 @RequestParam Long studentId) {
        try {
            User student = new User(); // Заглушка
            student.setId(studentId);
            student.setRole(com.education.platform.entities.Role.STUDENT);

            enrollmentService.completeCourse(enrollmentId, student);
            return ResponseEntity.ok("Курс успешно завершен");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}