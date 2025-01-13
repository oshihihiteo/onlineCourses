package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplinesRestClient;
import org.example.courseswebapplication.client.UserRestClient;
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
    private final UserRestClient userRestClient;
    private final CoursesRestClient coursesRestClient;

    @GetMapping
    public String getAllDisciplines(Model model){
        model.addAttribute("disciplines", this.disciplinesRestClient.findAllDisciplines());
        return "disciplines";
    }

    @GetMapping("/create")
    public String createDisciplineForm(Model model) {
        List<TeacherDTO> teachers = userRestClient.getAllTeachers();
        Iterable<Course> courses = coursesRestClient.findAllCourses();

        model.addAttribute("teachers", teachers);
        model.addAttribute("courses", courses);
        return "create-discipline";
    }

    @PostMapping("/create")
    public String createDiscipline(@ModelAttribute CreateOrEditDisciplineDTO dto) {
        this.disciplinesRestClient.createDiscipline(dto.name(),
                dto.studyHours(),
                dto.userId(),
                dto.courseId());
        return "redirect:/disciplines";
    }

}
