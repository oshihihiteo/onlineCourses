package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplineRestClient;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.payload.EditCoursePayload;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses/{id}")
public class CourseController {

    private final CoursesRestClient coursesRestClient;
    private final DisciplineRestClient disciplineRestClient;
    @GetMapping
    public String getCourse(@PathVariable("id") Long id, Model model) {
        Map<String, List<String>> courseDisciplines = this.disciplineRestClient.getDisciplinesByCourse(id);
        model.addAttribute("courseDisciplines", courseDisciplines);

        return "about-course";
    }
    @GetMapping("/edit")
    public String editCourseForm(@PathVariable("id") Long id, Model model){

        try {
            Course course = coursesRestClient.findCourseById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
            model.addAttribute("course", course); // Добавляем объект course в модель
            return "edit-course";
        } catch (IllegalArgumentException ex) {
            return "course-not-exist";
        }
    }
    @PostMapping("/edit")
    public String editCourse(@ModelAttribute("course") Course course, EditCoursePayload coursePayload){
        this.coursesRestClient.editCourse(course.id(),
                                    coursePayload.name(),
                                    coursePayload.description(),
                                    coursePayload.price(),
                                    coursePayload.duration());
        return "redirect:/courses/" + course.id();
        }
    @PostMapping("/delete")
    public String deleteCourse(@ModelAttribute("course") Course course){
        this.coursesRestClient.deleteCourse(course.id());
        return "redirect:/courses";
    }
}
