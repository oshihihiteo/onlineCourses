package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.TeachersDTO;
import org.example.coursesservice.entity.Teacher;
import org.example.coursesservice.service.TeacherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/restapi/teachers")
@RequiredArgsConstructor
public class TeachersRestController {
    private final TeacherService teacherService;

    @GetMapping
    public List<TeachersDTO> getAllTeachers() {
        return teacherService.findAllTeachers();
    }
}

