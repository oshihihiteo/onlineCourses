package org.example.courseswebapplication.service;

import org.example.courseswebapplication.entity.Course;

import java.util.Optional;

public interface CourseServiceInterface {
    Iterable<Course> findAllCourses();

    Optional<Course> findCourseById(Long id);


    Course createCourse(String name, String description, Integer price, Integer duration);

    void editCourse(Long id, String name, String description, Integer price, Integer duration);
    void deleteCourse(Long id);
}
