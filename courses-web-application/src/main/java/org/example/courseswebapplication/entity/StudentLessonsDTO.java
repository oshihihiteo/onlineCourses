package org.example.courseswebapplication.entity;

import java.sql.Date;
import java.sql.Time;

public record StudentLessonsDTO(String disciplineName, String lessonType,
                                Date timetable, Time lessonStartTime,
                                Time lessonEndTime, String teacherFullname) {
}
