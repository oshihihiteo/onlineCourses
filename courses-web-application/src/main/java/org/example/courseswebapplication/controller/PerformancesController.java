package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.DisciplinesRestClient;
import org.example.courseswebapplication.client.PerformancesRestClient;
import org.example.courseswebapplication.entity.DisciplinePerformanceDTO;
import org.example.courseswebapplication.entity.TeacherDisciplinesDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("performances")
public class PerformancesController {
    private final DisciplinesRestClient disciplinesRestClient;
    private final PerformancesRestClient performancesRestClient;

    @GetMapping("/discipline")
    public String getTeacherDisciplines(Model model){
        List<TeacherDisciplinesDTO> disciplines =
                disciplinesRestClient.getDisciplinesByTeacher();
        model.addAttribute("disciplines", disciplines);
        return "teacher-disciplines";
    }

    @GetMapping("/discipline/{id}")
    public String getDisciplinePerformances(@PathVariable Long id, Model model){
        List<DisciplinePerformanceDTO> performances =
                performancesRestClient.findDisciplinePerformances(id);
        model.addAttribute("performances", performances);
        return "discipline-performances";
    }
}
