package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.LessonsRestClient;
import org.example.courseswebapplication.entity.StudentOfGroupDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("lessons/{id}")
public class LessonController {
    private final LessonsRestClient lessonsRestClient;

    @GetMapping
    public String getStudentsForLesson(@PathVariable Long id, Model model){
        List<StudentOfGroupDTO> students = lessonsRestClient.findStudentsForLesson(id);
        model.addAttribute("students", students);
        return "lesson-group";
    }
}
