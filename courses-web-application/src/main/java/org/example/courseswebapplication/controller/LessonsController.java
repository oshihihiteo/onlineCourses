package org.example.courseswebapplication.controller;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.DisciplinesRestClient;
import org.example.courseswebapplication.client.LessonTypeRestClient;
import org.example.courseswebapplication.client.LessonsRestClient;
import org.example.courseswebapplication.client.TeachersRestClient;
import org.example.courseswebapplication.entity.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("lessons")
public class LessonsController {

    private final LessonsRestClient lessonsRestClient;
    private final TeachersRestClient teachersRestClient;
    private final LessonTypeRestClient lessonTypeRestClient;

    @GetMapping("/teacher")
    public String getTeacherLessons(Model model){
        model.addAttribute("lessons", this.lessonsRestClient.findTeacherLessons());
        return "teacher-lessons";
    }

    @GetMapping("/student")
    public String getStudentLessons(Model model){
        model.addAttribute("lessons", this.lessonsRestClient.findStudentLessons());
        return "student-lessons";
    }

    @GetMapping("/create")
    public String createLessonForm(Model model) {
        List<TeacherDisciplinesDTO> disciplines = teachersRestClient.getDisciplinesByTeacher();
        Iterable<LessonType> lessonTypes = lessonTypeRestClient.findAllLessonTypes();

        model.addAttribute("disciplines", disciplines);
        model.addAttribute("lessonTypes", lessonTypes);
        return "create-lesson";
    }

    @PostMapping("/create")
    public String createLesson(CreateLessonDTO dto) {
        CreateLessonDTO discipline = this.lessonsRestClient.createLesson(dto.disciplineId(),
                dto.lessonTypeId(),
                dto.timetable(),
                dto.startTime(),
                dto.endTime());
        return "redirect:/lessons/teacher";
    }

}
