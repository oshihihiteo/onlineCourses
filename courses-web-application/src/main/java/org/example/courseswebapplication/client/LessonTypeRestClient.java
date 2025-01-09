package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.LessonType;
import org.example.courseswebapplication.entity.TeacherLessonDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class LessonTypeRestClient {

    private static final ParameterizedTypeReference<Iterable<LessonType>>
            LESSON_TYPE_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    public Iterable<LessonType> findAllLessonTypes() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lesson_types")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(LESSON_TYPE_TYPE_REFERENCE);
    }
}
