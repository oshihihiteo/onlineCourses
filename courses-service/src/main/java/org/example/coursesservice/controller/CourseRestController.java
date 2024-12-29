package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.payload.EditCoursePayload;
import org.example.coursesservice.service.CourseService;
import org.example.coursesservice.service.DisciplineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/courses/{id}")
public class CourseRestController {
    private final CourseService courseService;
    private final DisciplineService disciplineService;
//    @GetMapping
//    public Course getCourse(@PathVariable("id") Long id){
//        Course course = this.courseService.findCourseById(id)
//                .orElseThrow(() -> new IllegalArgumentException(""));
//    return course;
//    }

    @GetMapping
    public Map<String, List<String>> getCourse(@PathVariable("id") Long id){
        return this.disciplineService.getDisciplinesByCourse(id);
    }

    @PatchMapping
    public ResponseEntity<Void> editCourse(@PathVariable("id") Long id,
                                           @RequestBody EditCoursePayload coursePayload){
        Course course = this.courseService.findCourseById(id)
                .orElseThrow(() -> new IllegalArgumentException(""));
        this.courseService.editCourse(course.getId(),
                coursePayload.name(),
                coursePayload.description(),
                coursePayload.price(),
                coursePayload.duration());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteCourse(@PathVariable("id") Long id){
    this.courseService.deleteCourse(id);
    return ResponseEntity.noContent().build();
    }
}
