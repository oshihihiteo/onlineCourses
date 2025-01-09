package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.StudentOfGroupDTO;
import org.example.coursesservice.service.LessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/restapi/lessons/{id}")
public class LessonRestController {

    private final LessonService lessonService;

    @GetMapping
    public ResponseEntity<List<StudentOfGroupDTO>> getStudentsForLesson (@PathVariable("id") Long id){
        List<StudentOfGroupDTO> studentsOfGroup = lessonService.findStudentsForLessons(id);
        return ResponseEntity.ok(studentsOfGroup);
    }

}
