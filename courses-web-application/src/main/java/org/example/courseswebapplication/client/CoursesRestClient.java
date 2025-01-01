package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.entity.CourseDTO;

import java.util.Optional;

public interface CoursesRestClient {

    Iterable<Course> findAllCourses();

    Optional<Course> findCourseById(Long id);


    Course createCourse(String name, String description, Integer price, Integer duration);

    void editCourse(Long id, String name, String description, Integer price, Integer duration);
    void deleteCourse(Long id);

    CourseDTO findAboutCourses(Long id);
}
