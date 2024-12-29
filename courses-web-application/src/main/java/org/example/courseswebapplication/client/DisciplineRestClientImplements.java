package org.example.courseswebapplication.client;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class DisciplineRestClientImplements implements DisciplineRestClient{
    private static final ParameterizedTypeReference<Map<String, List<String>>> COURSE_DISCIPLINES_TYPE_REFERENCE =
            new ParameterizedTypeReference<>() {};

    private final RestClient restClient;

    @Override
    public Map<String, List<String>> getDisciplinesByCourse(Long id) {
        return restClient
                .get()
                .uri("/restapi/courses/{id}", id)
                .retrieve()
                .body(COURSE_DISCIPLINES_TYPE_REFERENCE);
    }
}
