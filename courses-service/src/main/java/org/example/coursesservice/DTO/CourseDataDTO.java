package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDataDTO {
    private Long id;
    private String name;
    private String description;
    private Integer price;
    private Integer duration;

    private List<String> disciplines;

}
