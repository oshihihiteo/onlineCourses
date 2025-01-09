package org.example.coursesservice.service;

import org.example.coursesservice.DTO.CreateLessonDTO;
import org.example.coursesservice.DTO.StudentLessonsDTO;
import org.example.coursesservice.DTO.StudentOfGroupDTO;
import org.example.coursesservice.entity.Lesson;

import java.util.List;

public interface LessonServiceInterface {
    List<StudentLessonsDTO> findStudentLessons(Long UserId);

    Lesson createLesson(CreateLessonDTO dto);

    List<StudentOfGroupDTO> findStudentsForLessons(Long id);
}
