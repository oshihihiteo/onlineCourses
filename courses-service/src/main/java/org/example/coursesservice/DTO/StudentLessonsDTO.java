package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentLessonsDTO {
    private String disciplineName;
    private String lessonType;
    private Date timetable;
    private Time lessonStartTime;
    private Time lessonEndTime;
    private String teacherFullname;
}
