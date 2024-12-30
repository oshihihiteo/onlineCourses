package org.example.courseswebapplication.entity;

import java.util.List;

public record CourseDTO(Long id, String name, String description, Integer price, Integer duration, List<String> disciplines) {
}
