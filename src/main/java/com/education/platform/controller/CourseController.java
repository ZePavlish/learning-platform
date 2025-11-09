package com.education.platform.controller;

import com.education.platform.dto.CourseDTO;
import com.education.platform.services.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseDTO> getAllCourses() {
        return courseService.getPublishedCoursesDTO();
    }

    @GetMapping("/{id}")
    public String getCourse(@PathVariable Long id) {
        return "Детали курса " + id + " - будет реализовано позже";
    }
}