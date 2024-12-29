package org.example.coursesservice.service;


import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;

import java.util.List;
import java.util.Map;

public interface DisciplineServiceInterface {

    Map<String, List<String>> getDisciplinesByCourse(Long id);
}
