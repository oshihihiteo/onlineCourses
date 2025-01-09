package org.example.coursesservice.service;

import org.example.coursesservice.DTO.CourseDTO;
import org.example.coursesservice.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseServiceInterface {
    Iterable<Course> findAllCourses();

    Optional<Course> findCourseById(Long id);


    Course createCourse(String name, String description, Integer price, Integer duration);

    void editCourse(Long id, String name, String description, Integer price, Integer duration);
    void deleteCourse(Long id);

    CourseDTO findAboutCourse(Long id);
}
