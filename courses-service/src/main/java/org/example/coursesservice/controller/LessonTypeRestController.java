package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.entity.LessonType;
import org.example.coursesservice.service.LessonTypeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/lesson_types")
public class LessonTypeRestController {

    private final LessonTypeService lessonTypeService;

    @GetMapping
    public Iterable<LessonType> getAllLessonTypes(){
        return lessonTypeService.findAllLessonTypes();
    }
}
