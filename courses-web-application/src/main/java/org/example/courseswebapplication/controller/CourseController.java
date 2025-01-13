package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.GroupRestClient;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.entity.CourseDTO;
import org.example.courseswebapplication.entity.CreateGroupDTO;
import org.example.courseswebapplication.entity.CreateOrEditCourseDTO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses/{id}")
public class CourseController {

    private final CoursesRestClient restClient;
    private final GroupRestClient groupRestClient;

    @GetMapping
    public String getCourse(@PathVariable Long id, Model model) {
        CourseDTO course = this.restClient.findAboutCourses(id);
        model.addAttribute("course", course);
        return "about-course";
    }


    @GetMapping("/edit")
    public String editCourseForm(@PathVariable("id") Long id, Model model){
        String userRole = (String) model.getAttribute("role");
        if (userRole == null || !userRole.equals("ADMIN")) {
            return "redirect:/courses";
        }
        try {
            Course course = restClient.findCourseById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
            model.addAttribute("course", course); // Добавляем объект course в модель
            return "edit-course";
        } catch (IllegalArgumentException ex) {
            return "course-not-exist";
        }
    }
    @PostMapping("/edit")
    public String editCourse(@ModelAttribute("course") Course course, CreateOrEditCourseDTO coursePayload){
        this.restClient.editCourse(course.id(),
                                    coursePayload.name(),
                                    coursePayload.description(),
                                    coursePayload.price(),
                                    coursePayload.duration());
        return "redirect:/courses/" + course.id();
        }
    @PostMapping("/delete")
    public String deleteCourse(@ModelAttribute("course") Course course){
        this.restClient.deleteCourse(course.id());
        return "redirect:/courses";
    }

    @PostMapping("/request")
    public String createCourseRequest(@PathVariable Long id){
        this.restClient.createCourseRequest(id);
        return "course-request-created";
    }

    @GetMapping("/group")
    public String createGroupForCourseFrom(@PathVariable Long id, Model model){
        String userRole = (String) model.getAttribute("role");
        if (userRole == null || !userRole.equals("ADMIN")) {
            return "redirect:/courses";
        }
        model.addAttribute("courseId", id);
        return "create-group";
    }

    @PostMapping("/group")
    public String createGroupForCourse(@PathVariable Long id, @ModelAttribute CreateGroupDTO dto){
        this.groupRestClient.createGroup(id, dto.name());
        return "redirect:/courses/" + id;
    }
}
