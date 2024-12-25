package org.example.courseswebapplication.payload;

public record EditCoursePayload(String name, String description, Integer price, Integer duration) {
}
