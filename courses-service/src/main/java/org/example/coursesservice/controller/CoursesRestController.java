package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.payload.NewCoursePayload;
import org.example.coursesservice.service.CourseService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/courses")
public class CoursesRestController {
    private final CourseService courseService;

    @GetMapping
    public Iterable<Course> getAllCourses(){
        return this.courseService.findAllCourses();
    }

    @PostMapping()
    public ResponseEntity<Course> createCourse(@RequestBody NewCoursePayload coursePayload,
                                               UriComponentsBuilder uriComponentsBuilder){
        Course course = this.courseService.createCourse(coursePayload.name(),
                coursePayload.description(),
                coursePayload.price(),
                coursePayload.duration() );
        return ResponseEntity.created(uriComponentsBuilder
                .replacePath("restapi/courses/{id}")
                        .build(Map.of("id", course.getId())))
                .body(course);
    }
}
