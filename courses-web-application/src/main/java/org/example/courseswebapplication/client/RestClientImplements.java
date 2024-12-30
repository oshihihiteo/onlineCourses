package org.example.courseswebapplication.client;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.payload.EditCoursePayload;
import org.example.courseswebapplication.payload.NewCoursePayload;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class RestClientImplements implements CoursesRestClient {
    private static final ParameterizedTypeReference<Iterable<Course>>
            COURSES_TYPE_REFERENCE =
            new ParameterizedTypeReference<>() {
            };

    private final RestClient restClient;

    @Override
    public Iterable<Course> findAllCourses() {
        return this.restClient
                .get()
                .uri("/restapi/courses")
                .retrieve()
                .body(COURSES_TYPE_REFERENCE);
    }

    @Override
    public Optional<Course> findCourseById(Long id) {
        try {
            return Optional.ofNullable(this.restClient.get()
                    .uri("/restapi/courses/{id}", id)
                    .retrieve()
                    .body(Course.class));
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }

    @Override
    public Course createCourse(String name, String description, Integer price, Integer duration) {
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/courses")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new NewCoursePayload(name, description, price, duration))
                    .retrieve()
                    .body(Course.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    @Override
    public void editCourse(Long id, String name, String description, Integer price, Integer duration) {
        try {
            this.restClient
                    .patch()
                    .uri("/restapi/courses/{id}", id)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new EditCoursePayload(name, description, price, duration))
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    @Override
    public void deleteCourse(Long id) {
        try {
            this.restClient
                    .delete()
                    .uri("/restapi/courses/{id}", id)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound exception) {
            throw new IllegalArgumentException(exception);
        }
    }
}
