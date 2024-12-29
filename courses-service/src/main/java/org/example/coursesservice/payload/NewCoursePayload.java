package org.example.coursesservice.payload;

public record NewCoursePayload(String name, String description, Integer price, Integer duration) {
}
