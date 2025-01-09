package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplinesRestClient;
import org.example.courseswebapplication.client.TeachersRestClient;
import org.example.courseswebapplication.client.TeachersRestClientImplements;
import org.example.courseswebapplication.entity.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/disciplines")
public class DisciplinesController {
    private final DisciplinesRestClient disciplinesRestClient;
    private final TeachersRestClient teachersRestClient;
    private final CoursesRestClient coursesRestClient;

    @GetMapping
    public String getAllDisciplines(Model model){
        model.addAttribute("disciplines", this.disciplinesRestClient.findAllDisciplines());
        return "disciplines";
    }

    @GetMapping("/create")
    public String createDisciplineForm(Model model) {
        List<TeachersDTO> teachers = teachersRestClient.getAllTeachers();
        Iterable<Course> courses = coursesRestClient.findAllCourses();

        model.addAttribute("teachers", teachers);
        model.addAttribute("courses", courses);
        return "create-discipline";
    }

    @PostMapping("/create")
    public String createDiscipline(@ModelAttribute CreateDisciplineDTO dto) {
        CreateDisciplineDTO discipline = this.disciplinesRestClient.createDiscipline(dto.name(),
                dto.studyHours(),
                dto.teacherId(),
                dto.courseId());
        return "redirect:/disciplines";
    }

}
