package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateLessonDTO {
    private Long disciplineId;
    private Long lessonTypeId;
    private Date timetable;
    private Time startTime;
    private Time endTime;
}