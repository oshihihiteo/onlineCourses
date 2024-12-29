package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.payload.NewCoursePayload;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CoursesController {
    private final CoursesRestClient coursesRestClient;

    @GetMapping()
    public String getAllCourses(Model model){
        model.addAttribute("courses", this.coursesRestClient.findAllCourses());
        return "courses";
    }
    @GetMapping("/create")
    public String createCourseForm() {
        return "create-course";
    }

    @PostMapping("/create")
    public String createCourse(NewCoursePayload coursePayload){
        Course course = this.coursesRestClient.createCourse(coursePayload.name(),
                                        coursePayload.description(),
                                        coursePayload.price(),
                                        coursePayload.duration() );
        return "redirect:/courses/" + course.id();
    }
}
