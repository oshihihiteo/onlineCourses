package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateDisciplineDTO {
    private String name;             // Название дисциплины
    private Integer studyHours;      // Количество учебных часов
    private Long teacherId;          // ID преподавателя (используется при создании дисциплины)
    private Long courseId;           // ID курса (используется при создании дисциплины)
}

