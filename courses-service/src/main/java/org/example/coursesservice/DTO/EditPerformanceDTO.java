package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EditPerformanceDTO {
    private Long userId;
    private Long presenceId;
    private Long gradeId;
}
