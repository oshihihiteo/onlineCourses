package org.example.courseswebapplication.entity;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

public record CreateLessonDTO(Long disciplineId, Long lessonTypeId, Date timetable, Time startTime, Time endTime) {}


