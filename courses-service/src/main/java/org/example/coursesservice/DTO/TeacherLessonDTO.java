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
        private Long courseId;
        private String courseName;
        private Long disciplineId;
        private String disciplineName;
        private Long lessonTypeId;
        private String lessonTypeName;
        private Long timetableId;
        private Date timetableDate;
        private Time lessonStartTime;
        private Time lessonEndTime;
        private Long teacherId;
        private Long userId;
        private Long groupId;
        private String groupName;
        private Long lessonId;
    }
