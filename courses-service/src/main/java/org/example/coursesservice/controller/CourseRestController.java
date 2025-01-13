package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CourseDataDTO;
import org.example.coursesservice.DTO.CreateCourseRequestDTO;
import org.example.coursesservice.DTO.CreateOrEditCourseDTO;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.CourseRequest;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.CourseRequestService;
import org.example.coursesservice.service.CourseService;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/courses/{id}")
public class CourseRestController {
    private final CourseService courseService;
    private final CourseRequestService courseRequestService;
    private final UserService userService;

    @GetMapping
    public CourseDataDTO getCourse(@PathVariable("id") Long id){
        return this.courseService.findAboutCourse(id);
    }

    @PatchMapping
    public ResponseEntity<Void> editCourse(@PathVariable("id") Long id,
                                           @RequestBody CreateOrEditCourseDTO coursePayload){
        Course course = this.courseService.findCourseById(id)
                .orElseThrow(() -> new IllegalArgumentException(""));
        this.courseService.editCourse(course.getId(),
                coursePayload.getName(),
                coursePayload.getDescription(),
                coursePayload.getPrice(),
                coursePayload.getDuration());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteCourse(@PathVariable("id") Long id){
        this.courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/request")
    public ResponseEntity<?> createCourseRequest(@PathVariable Long id){
        String login = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(login);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            CreateCourseRequestDTO dto = new CreateCourseRequestDTO(user.getId(), id);
            CourseRequest courseRequest= this.courseRequestService.createCourseRequest(dto);
            return ResponseEntity.ok(courseRequest);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }
}
