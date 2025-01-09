package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.Discipline;
import org.example.courseswebapplication.entity.DisciplineDTO;

import java.util.Optional;

public interface DisciplineRestClient {
    DisciplineDTO findAboutDiscipline(Long id);

    void editDiscipline(Long id, String name, Integer studyHours, Long teacherId, Long coursesId);

    void deleteDiscipline(Long id);

    Optional<DisciplineDTO> findDisciplineById(Long id);
}
