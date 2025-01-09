package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateLessonDTO;
import org.example.coursesservice.DTO.StudentLessonsDTO;
import org.example.coursesservice.DTO.StudentOfGroupDTO;
import org.example.coursesservice.DTO.TeacherLessonDTO;
import org.example.coursesservice.entity.Lesson;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.GroupService;
import org.example.coursesservice.service.LessonService;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/restapi/lessons")
public class LessonsRestController {
    private final LessonService lessonService;
    private final UserService userService;
    private final GroupService groupService;

    @GetMapping("/teacher")
    public ResponseEntity<?> getLessonsByTeacher() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            List<TeacherLessonDTO> lessons= lessonService.getTeacherLessons(user.getId());
            return ResponseEntity.ok(lessons);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
    }

    @GetMapping("/student")
    public ResponseEntity<?> getLessonsByStudent() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            List<StudentLessonsDTO> lessons= lessonService.findStudentLessons(user.getId());
            return ResponseEntity.ok(lessons);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found");
    }

    @PostMapping
    public ResponseEntity<CreateLessonDTO> createLesson(@RequestBody CreateLessonDTO dto){
        Lesson lesson= lessonService.createLesson(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
}
