package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplineRestClient;
import org.example.courseswebapplication.client.UserRestClient;
import org.example.courseswebapplication.entity.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/disciplines/{id}")
public class DisciplineController {

    private final DisciplineRestClient disciplineRestClient;
    private final UserRestClient userRestClient;
    private final CoursesRestClient coursesRestClient;

    @GetMapping
    public String getDiscipline(@PathVariable("id") Long id, Model model) {
        DisciplineDataDTO discipline = this.disciplineRestClient.findAboutDiscipline(id);
        model.addAttribute("id", id);
        model.addAttribute("discipline", discipline);
        return "about-discipline";
    }

    @GetMapping("/edit")
    public String editDisciplineForm(@PathVariable("id") Long id, Model model){
            List<TeacherDTO> teachers = userRestClient.getAllTeachers();
            Iterable<Course> courses = coursesRestClient.findAllCourses();
            DisciplineDataDTO discipline = disciplineRestClient.findDisciplineById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Discipline not found with id: " + id));
            model.addAttribute("id", id);
            model.addAttribute("discipline", discipline);
            model.addAttribute("teachers", teachers);
            model.addAttribute("courses", courses);
            return "edit-discipline";
    }
    @PostMapping("/edit")
    public String editCourse(@PathVariable("id") Long id, @ModelAttribute CreateOrEditDisciplineDTO dto){
        this.disciplineRestClient.editDiscipline(id,
                dto.name(),
                dto.studyHours(),
                dto.userId(),
                dto.courseId());
        return "redirect:/disciplines/" + id;
    }
    @PostMapping("/delete")
    public String deleteCourse(@PathVariable Long id){
        this.disciplineRestClient.deleteDiscipline(id);
        return "redirect:/disciplines";
    }
}
