package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.payload.EditCoursePayload;
import org.example.courseswebapplication.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses/{id}")
public class CourseController {

    private final CourseService courseService;
    @GetMapping
    public String getCourse(@PathVariable("id") Long id, Model model) {
        Course course = this.courseService.findCourseById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
        model.addAttribute("course", course);
        model.addAttribute("disciplines", course.getDisciplines()); // Предположим, у курса есть getDisciplines()
        return "about-course";
    }
    @GetMapping("/edit")
    public String editCourseForm(@PathVariable("id") Long id, Model model){

        try {
            Course course = courseService.findCourseById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
            model.addAttribute("course", course); // Добавляем объект course в модель
            return "edit-course";
        } catch (IllegalArgumentException ex) {
            return "course-not-exist";
        }
    }
    @PostMapping("/edit")
    public String editCourse(@ModelAttribute("course") Course course, EditCoursePayload coursePayload){
        this.courseService.editCourse(course.getId(),
                                    coursePayload.name(),
                                    coursePayload.description(),
                                    coursePayload.price(),
                                    coursePayload.duration());
        return "redirect:/courses/" + course.getId();
        }
    @PostMapping("/delete")
    public String deleteCourse(@ModelAttribute("course") Course course){
        this.courseService.deleteCourse(course.getId());
        return "redirect:/courses";
    }
}
