package com.education.platform.services;

import com.education.platform.dto.CourseDTO;
import com.education.platform.entities.Course;
import com.education.platform.entities.User;
import com.education.platform.exceptions.CourseNotFoundException;
import com.education.platform.repositories.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Старые методы остаются для внутренней логики
    public Course createCourse(Course course, User teacher) {
        if (!teacher.getRole().name().equals("TEACHER")) {
            throw new IllegalArgumentException("Только преподаватели могут создавать курсы");
        }
        course.setTeacher(teacher);
        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public List<Course> getPublishedCourses() {
        return courseRepository.findByIsPublishedTrue();
    }

    // НОВЫЙ метод с DTO для API
    @Transactional(readOnly = true)
    public List<CourseDTO> getPublishedCoursesDTO() {
        List<Course> courses = courseRepository.findByIsPublishedTrue();

        return courses.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Метод для конвертации Entity в DTO
    private CourseDTO convertToDTO(Course course) {
        return new CourseDTO(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getTeacher().getName(), // Безопасно - teacher всегда есть
                course.getCategory() != null ? course.getCategory().getName() : null,
                course.getStartDate(),
                course.getDuration(),
                course.getIsPublished()
        );
    }

    // Остальные методы...
    public Course publishCourse(Long courseId, User teacher) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Курс не найден"));
        if (!course.getTeacher().getId().equals(teacher.getId())) {
            throw new IllegalArgumentException("Только владелец курса может публиковать его");
        }
        course.setIsPublished(true);
        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public List<Course> getCoursesByTeacher(User teacher) {
        return courseRepository.findByTeacher(teacher);
    }

    @Transactional(readOnly = true)
    public Course getCourseWithModules(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new CourseNotFoundException("Курс не найден"));
    }
}