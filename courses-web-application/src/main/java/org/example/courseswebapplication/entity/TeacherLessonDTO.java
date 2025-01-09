package org.example.courseswebapplication.entity;

import java.sql.Date;
import java.sql.Time;

public record TeacherLessonDTO(Long courseId, String courseName,
                               Long disciplineId, String disciplineName,
                               Long lessonTypeId, String lessonTypeName,
                               Long timetableId, Date timetableDate,
                               Time lessonStartTime, Time lessonEndTime,
                               Long teacherId, Long userId,
                               Long groupId, String groupName,
                               Long lessonId) {}
