package org.example.coursesservice.payload;

public record EditCoursePayload(String name, String description, Integer price, Integer duration) {
}
