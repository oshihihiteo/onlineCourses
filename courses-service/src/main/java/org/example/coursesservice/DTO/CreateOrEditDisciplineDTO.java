package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrEditDisciplineDTO {
    private String name;
    private Integer studyHours;
    private Long userId;
    private Long courseId;
}

