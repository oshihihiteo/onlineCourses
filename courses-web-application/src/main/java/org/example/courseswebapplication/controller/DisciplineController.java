package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.DisciplineRestClient;
import org.example.courseswebapplication.entity.Course;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/discipline")
public class DisciplineController {
    private final DisciplineRestClient disciplineRestClient;

    @GetMapping
    public String getCourseSubjects(@PathVariable Long id, Model model) {
        Map<String, List<String>> courseSubjects = this.disciplineRestClient.getDisciplinesByCourse(id);
        model.addAttribute("courseSubjects", courseSubjects);
        return "discipline/list";
    }

}
