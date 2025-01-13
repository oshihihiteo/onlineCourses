package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DisciplinePerformanceDTO {
    private String groupName;
    private String userFullName;
    private Float avgGrade;
    private Long skips;
    private Long skipsByReason;
}
