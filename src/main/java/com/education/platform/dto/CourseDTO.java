package com.education.platform.dto;

import java.time.LocalDate;

public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private String teacherName;
    private String categoryName;
    private LocalDate startDate;
    private Integer duration;
    private Boolean isPublished;

    // Конструктор из Entity
    public CourseDTO(Long id, String title, String description, String teacherName,
                     String categoryName, LocalDate startDate, Integer duration, Boolean isPublished) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.teacherName = teacherName;
        this.categoryName = categoryName;
        this.startDate = startDate;
        this.duration = duration;
        this.isPublished = isPublished;
    }

    // Геттеры
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getTeacherName() { return teacherName; }
    public String getCategoryName() { return categoryName; }
    public LocalDate getStartDate() { return startDate; }
    public Integer getDuration() { return duration; }
    public Boolean getIsPublished() { return isPublished; }
}