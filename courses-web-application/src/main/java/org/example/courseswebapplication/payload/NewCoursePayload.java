package org.example.courseswebapplication.payload;

public record NewCoursePayload(String name, String description, Integer price, Integer duration) {
}
