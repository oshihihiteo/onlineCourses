package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.TeacherDisciplinesDTO;
import org.example.courseswebapplication.entity.TeachersDTO;

import java.util.List;

public interface TeachersRestClient {
    List<TeachersDTO> getAllTeachers();

    List<TeacherDisciplinesDTO> getDisciplinesByTeacher();
}
