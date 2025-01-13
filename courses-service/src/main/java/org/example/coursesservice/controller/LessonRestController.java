package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.EditPerformanceDTO;
import org.example.coursesservice.DTO.PerformanceDTO;
import org.example.coursesservice.DTO.StudentOfGroupDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.LessonService;
import org.example.coursesservice.service.PerformanceService;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/restapi/lessons/{id}")
public class LessonRestController {

    private final LessonService lessonService;
    private final PerformanceService performanceService;

    @GetMapping
    public ResponseEntity<List<PerformanceDTO>> getLessonPerformances (@PathVariable("id") Long id){
        List<PerformanceDTO> performances = performanceService.findLessonPerformances(id);
        return ResponseEntity.ok(performances);
    }

    @PostMapping("/grades")
    public ResponseEntity<EditPerformanceDTO> setPerformanceToStudent(@PathVariable("id") Long id,
                                                                      @RequestBody EditPerformanceDTO dto) {
        EditPerformanceDTO performanceDTO = this.performanceService.setPerformance(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(performanceDTO);

    }
}
