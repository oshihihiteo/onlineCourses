package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplineRestClient;
import org.example.courseswebapplication.client.TeachersRestClient;
import org.example.courseswebapplication.entity.*;
import org.example.courseswebapplication.payload.EditCoursePayload;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/disciplines/{id}")
public class DisciplineController {

    private final DisciplineRestClient disciplineRestClient;
    private final TeachersRestClient teachersRestClient;
    private final CoursesRestClient coursesRestClient;

    @GetMapping
    public String getDiscipline(@PathVariable Long id, Model model) {
        DisciplineDTO discipline = this.disciplineRestClient.findAboutDiscipline(id);
        model.addAttribute("discipline", discipline);
        return "about-discipline";
    }

    @GetMapping("/edit")
    public String editDisciplineForm(@PathVariable("id") Long id, Model model){
        try {
            List<TeachersDTO> teachers = teachersRestClient.getAllTeachers();
            Iterable<Course> courses = coursesRestClient.findAllCourses();
            DisciplineDTO discipline = disciplineRestClient.findDisciplineById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Discipline not found with id: " + id));
            model.addAttribute("discipline", discipline);
            model.addAttribute("teachers", teachers);
            model.addAttribute("courses", courses);
            return "edit-discipline";
        } catch (IllegalArgumentException ex) {
            return "course-not-exist"; //todo убрать
        }
    }
    @PostMapping("/edit")
    public String editCourse(@ModelAttribute("discipline") DisciplineDTO discipline, CreateDisciplineDTO dto){
        this.disciplineRestClient.editDiscipline(discipline.id(),
                dto.name(),
                dto.studyHours(),
                dto.teacherId(),
                dto.courseId());
        return "redirect:/disciplines/" + discipline.id();
    }
    @PostMapping("/delete")
    public String deleteCourse(@ModelAttribute("discipline") Discipline discipline){
        this.disciplineRestClient.deleteDiscipline(discipline.id());
        return "redirect:/disciplines";
    }
}
