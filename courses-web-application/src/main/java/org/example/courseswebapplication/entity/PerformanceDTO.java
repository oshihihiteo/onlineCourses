package org.example.courseswebapplication.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PerformanceDTO {
    private Long userId;
    private Long presenceId;
    private Long gradeId;
    private String userFullName;
    private Long performanceId;
}

