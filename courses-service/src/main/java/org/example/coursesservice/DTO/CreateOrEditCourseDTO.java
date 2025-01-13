package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrEditCourseDTO {
    private String name;
    private String description;
    private Integer price;
    private Integer duration;
}
