package org.example.courseswebapplication.service;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseService implements CourseServiceInterface {
    private final CourseRepository courseRepository;

    @Override
    public Iterable<Course> findAllCourses() {
        return this.courseRepository.findAll();
    }

    @Override
    public Optional<Course> findCourseById(Long id) {
        return this.courseRepository.findById(id);
    }

    @Override
    public Course createCourse(String name, String description, Integer price, Integer duration){
       return this.courseRepository.save(new Course(null, name, description, price, duration, null));
    }

    @Override
    public void editCourse(Long id, String name, String description, Integer price, Integer duration) {
        this.courseRepository.findById(id).ifPresentOrElse(course -> {
            course.setName(name);
            course.setDescription(description);
            course.setPrice(price);
            course.setDuration(duration);
            this.courseRepository.save(course);
        }, () -> {throw new NoSuchElementException();});
    }

    public void deleteCourse(Long id) {
        this.courseRepository.deleteById(id);
    }
}
