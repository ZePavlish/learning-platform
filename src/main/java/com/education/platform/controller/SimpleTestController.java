package com.education.platform.controller;

import com.education.platform.services.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleTestController {

    private final CourseService courseService;

    public SimpleTestController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/api/simple/test")
    public String simpleTest() {
        try {
            var courses = courseService.getPublishedCourses();
            return "Работает! Курсов: " + courses.size();
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage() + " | " + e.getClass().getSimpleName();
        }
    }

    @GetMapping("/api/simple/courses")
    public Object getCourses() {
        try {
            return courseService.getPublishedCoursesDTO(); // ← ИСПОЛЬЗУЕМ DTO!
        } catch (Exception e) {
            return "Ошибка: " + e.getMessage() + " | " + e.getClass().getSimpleName();
        }
    }
}