package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.Course;
import org.springframework.core.ParameterizedTypeReference;

import java.util.List;
import java.util.Map;

public interface DisciplineRestClient {
    Map<String, List<String>> getDisciplinesByCourse(Long id);
}
