package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DisciplineDataDTO {
    private String name; // Название дисциплины
    private Integer studyHours; // Количество часов
    private String courseName; // Название курса
    private String userSurname; // Фамилия преподавателя
    private String userName; // Имя преподавателя
    private String userPatronymic; // Отчество преподавателя
}
