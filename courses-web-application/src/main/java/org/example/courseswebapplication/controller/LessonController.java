package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.LessonsRestClient;
import org.example.courseswebapplication.entity.PerformanceDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("lessons/{id}")
public class LessonController {
    private final LessonsRestClient lessonsRestClient;

    @GetMapping
    public String getLessonPerformances(@PathVariable Long id, Model model){
        List<PerformanceDTO> performances = lessonsRestClient.findLessonPerformances(id);
        model.addAttribute("lessonId", id);
        model.addAttribute("performances", performances);
        return "lesson-performances";
    }
    @GetMapping("/grades")
    public String setPerformancesForm(@PathVariable Long id, Model model) {
        List<PerformanceDTO> performances = lessonsRestClient.findLessonPerformances(id);
        model.addAttribute("lessonId", id);
        model.addAttribute("performances", performances);
        return "set-performances";
    }

    @PostMapping("/grades")
    public String setGrades(
            @PathVariable Long id,
            @RequestParam List<Long> userIds,
            @RequestParam List<Long> presenceIds,
            @RequestParam List<Long> gradeIds) {

        for (int i =0; i < userIds.size(); i++){
            this.lessonsRestClient.setPerformanceToStudent(id,
                    userIds.get(i),
                    presenceIds.get(i),
                    gradeIds.get(i));
        }
        return "redirect:/lessons/" + id;
    }
}
