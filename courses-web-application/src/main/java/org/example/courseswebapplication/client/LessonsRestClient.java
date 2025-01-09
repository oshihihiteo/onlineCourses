package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.CreateLessonDTO;
import org.example.courseswebapplication.entity.StudentLessonsDTO;
import org.example.courseswebapplication.entity.StudentOfGroupDTO;
import org.example.courseswebapplication.entity.TeacherLessonDTO;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

public interface LessonsRestClient {
    List<TeacherLessonDTO> findTeacherLessons();

    List<StudentLessonsDTO> findStudentLessons();

    CreateLessonDTO createLesson (Long disciplineId, Long lessonTypeId,
                                  Date timetable, Time startTime,
                                  Time endTime);

    List<StudentOfGroupDTO> findStudentsForLesson(Long id);
}
