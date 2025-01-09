package org.example.courseswebapplication.entity;

public record CreateDisciplineDTO(String name, Integer studyHours, Long teacherId, Long courseId) {
}
