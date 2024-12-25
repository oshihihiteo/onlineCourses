package org.example.courseswebapplication.repository;

import org.example.courseswebapplication.entity.Course;
import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, Long> {
}
