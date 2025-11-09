package com.education.platform;

import com.education.platform.dto.CourseDTO;
import com.education.platform.services.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class CourseServiceIntegrationTest {

    @Autowired
    private CourseService courseService;

    @Test
    void testGetPublishedCourses() {
        // When
        List<CourseDTO> courses = courseService.getPublishedCoursesDTO();

        // Then
        assertNotNull(courses, "Список курсов не должен быть null");
        assertFalse(courses.isEmpty(), "Список курсов не должен быть пустым");
        assertEquals("Java для начинающих", courses.get(0).getTitle());
        assertEquals("Мария Сидорова", courses.get(0).getTeacherName());
    }

    @Test
    void testCourseProperties() {
        // When
        List<CourseDTO> courses = courseService.getPublishedCoursesDTO();
        CourseDTO course = courses.get(0);

        // Then
        assertTrue(course.getIsPublished(), "Курс должен быть опубликован");
        assertEquals("Программирование", course.getCategoryName());
        assertEquals(12, course.getDuration());
    }
}