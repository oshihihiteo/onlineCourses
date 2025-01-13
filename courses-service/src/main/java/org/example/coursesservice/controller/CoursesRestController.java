package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateOrEditCourseDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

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
    public ResponseEntity<?> createCourse(@RequestBody CreateOrEditCourseDTO coursePayload,
                                               UriComponentsBuilder uriComponentsBuilder){
        Course course = this.courseService.createCourse(coursePayload.getName(),
                coursePayload.getDescription(),
                coursePayload.getPrice(),
                coursePayload.getDuration() );
        return ResponseEntity.status(HttpStatus.CREATED).body(course);
    }
}
