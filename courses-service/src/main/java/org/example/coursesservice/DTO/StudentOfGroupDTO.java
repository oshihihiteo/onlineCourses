package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentOfGroupDTO {

    private Long studentId;
    private String studentFullName;
    private String groupName;

}
