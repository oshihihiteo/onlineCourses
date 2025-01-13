package org.example.courseswebapplication.entity;

public record DisciplinePerformanceDTO(String groupName, String userFullName,
                                       Float avgGrade, Long skips, Long skipsByReason) {
}
