package org.example.courseswebapplication.entity;

import java.sql.Date;
import java.sql.Time;

public record TeacherLessonDTO(String courseName,String disciplineName,
                               String lessonTypeName, Long lessonId,
                               Date timetableDate, Time lessonStartTime,
                               Time lessonEndTime, String groupName) {}
