package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.sql.Date;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class TeacherLessonDTO {
        private String courseName;
        private String disciplineName;
        private String lessonTypeName;
        private Long lessonId;
        private Date timetableDate;
        private Time lessonStartTime;
        private Time lessonEndTime;
        private String groupName;
    }
