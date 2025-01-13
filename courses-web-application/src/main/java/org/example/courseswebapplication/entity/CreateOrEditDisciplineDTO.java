package org.example.courseswebapplication.entity;

public record CreateOrEditDisciplineDTO(String name, Integer studyHours, Long userId, Long courseId) {
}
