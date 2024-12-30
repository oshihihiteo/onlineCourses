package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.CourseDTO;

public interface CourseRestClient {

    CourseDTO findAboutCourses(Long id);
}
