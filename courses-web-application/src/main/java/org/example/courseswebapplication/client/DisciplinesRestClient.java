package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.CreateDisciplineDTO;
import org.example.courseswebapplication.entity.Discipline;
import org.example.courseswebapplication.entity.DisciplineDTO;

public interface DisciplinesRestClient {
    Iterable<Discipline> findAllDisciplines();

    CreateDisciplineDTO createDiscipline(String name, Integer studyHours, Long teacherId, Long courseId);
}
