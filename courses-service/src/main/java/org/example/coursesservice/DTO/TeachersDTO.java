package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeachersDTO {
    private Long id;           // Идентификатор преподавателя
    private String fullName;   // Полное имя преподавателя (например, "Иванов Иван Иванович")
}

