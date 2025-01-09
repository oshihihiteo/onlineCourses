package org.example.coursesservice.service;

import org.example.coursesservice.DTO.CreateDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.DTO.TeacherLessonDTO;
import org.example.coursesservice.entity.Discipline;

import java.util.List;
import java.util.Optional;

public interface DisciplineServiceInterface {
    Iterable<Discipline> findAllDisciplines();

    Optional<Discipline> findDisciplineById(Long id);

    DisciplineDTO findAboutDiscipline(Long id);

    DisciplineDTO createDiscipline(CreateDisciplineDTO disciplineDTO);

    void editDiscipline(Long id, String name, Integer studyHours, Long teacherId, Long courseId);

    void deleteDiscipline(Long id);

    List<TeacherDisciplinesDTO> getDisciplinesByTeacher(Long id);
}
