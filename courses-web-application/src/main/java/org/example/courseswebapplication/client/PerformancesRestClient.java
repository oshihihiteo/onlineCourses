package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.DisciplinePerformanceDTO;
import org.example.courseswebapplication.entity.LessonType;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class PerformancesRestClient {

    private static final ParameterizedTypeReference<List<DisciplinePerformanceDTO>>
            DISCIPLINE_PERFORMANCE_DTO = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    public List<DisciplinePerformanceDTO> findDisciplinePerformances(Long id) {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/performances/{id}", id)
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(DISCIPLINE_PERFORMANCE_DTO);
    }
}
