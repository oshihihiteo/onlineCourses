package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.repository.DisciplineRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DisciplineService implements DisciplineServiceInterface{

    private final DisciplineRepository disciplineRepository;

    @Override
    public Map<String, List<String>> getDisciplinesByCourse(Long courseId) {
        List<Object[]> rawResults = disciplineRepository.findDisciplinesByCourseId(courseId);

        Map<String, List<String>> result = new LinkedHashMap<>();

        if (!rawResults.isEmpty()) {
            String courseName = (String) rawResults.get(0)[1];
            List<String> disciplines = rawResults.stream()
                    .map(row -> (String) row[2])
                    .collect(Collectors.toList());
            result.put(courseName, disciplines);
        }

        return result;
    }

}
