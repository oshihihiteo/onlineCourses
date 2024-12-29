package org.example.coursesservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "lesson")
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "stert_time")
    private Time startTime; //todo уточнить тип
    @Column(name = "end_time")
    private Time endTime; //todo тут тоже

    @ManyToOne
    @JoinColumn(name = "lesson_type_id")
    private LessonType lessonTypeId;

    @ManyToOne
    @JoinColumn(name = "timetable_id")
    private Timetable timetableId;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private Group groupId;

    @ManyToOne
    @JoinColumn(name = "discipline_id")
    private Discipline disciplineId;

    @OneToMany(mappedBy = "lessonId")
    private List<Performance> performanceList;
}
