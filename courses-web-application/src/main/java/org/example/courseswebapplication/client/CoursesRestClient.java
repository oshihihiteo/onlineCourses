package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.entity.CourseDTO;
import org.example.courseswebapplication.entity.CreateCourseRequestDTO;
import org.example.courseswebapplication.entity.CreateOrEditCourseDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CoursesRestClient{
    private static final ParameterizedTypeReference<Iterable<Course>>
            COURSES_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<CourseDTO>
            COURSE_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    public Iterable<Course> findAllCourses() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/courses")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(COURSES_TYPE_REFERENCE);
    }

    public Optional<Course> findCourseById(Long id) {
        String token = (String) session.getAttribute("token");
        try {
            return Optional.ofNullable(this.restClient.get()
                    .uri("/restapi/courses/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .body(Course.class));
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }

    public Course createCourse(String name, String description, Integer price, Integer duration) {
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/courses")
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateOrEditCourseDTO(name, description, price, duration))
                    .retrieve()
                    .body(Course.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    public void editCourse(Long id, String name, String description, Integer price, Integer duration) {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .patch()
                    .uri("/restapi/courses/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateOrEditCourseDTO(name, description, price, duration))
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    public void deleteCourse(Long id) {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .delete()
                    .uri("/restapi/courses/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound exception) {
            throw new IllegalArgumentException(exception);
        }
    }

    public CourseDTO findAboutCourses(Long id) {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/courses/{id}", id)
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(COURSE_TYPE_REFERENCE);
    }

    public void createCourseRequest(Long id){
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .post()
                    .uri("/restapi/courses/{id}/request", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }
}
