package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DisciplineDTO {
    private Long id; // ID дисциплины
    private String name; // Название дисциплины
    private Integer studyHours; // Количество часов
    private Long courseId; // ID курса
    private String courseName; // Название курса

    private Long teacherId; // ID преподавателя
    private String teacherSurname; // Фамилия преподавателя
    private String teacherName; // Имя преподавателя
    private String teacherPatronymic; // Отчество преподавателя

    private String teacherQualification; // Квалификация преподавателя
    private String teacherSpecialization; // Специализация преподавателя
    private Integer teacherStage; // Стаж преподавателя
}
