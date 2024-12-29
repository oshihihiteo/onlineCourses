package org.example.courseswebapplication.entity;

import java.util.List;

public record Discipline(Long id, String name, Integer studyHours, Course courseId, Teacher teacherId, List<Lesson> lesson) {
}
