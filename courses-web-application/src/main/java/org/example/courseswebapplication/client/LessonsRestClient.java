package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.*;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

@RequiredArgsConstructor
public class LessonsRestClient {
    private static final ParameterizedTypeReference<List<TeacherLessonDTO>>
            TEACHER_LESSONS_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };
    private static final ParameterizedTypeReference<List<StudentLessonsDTO>>
            STUDENT_LESSONS_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };
    private static final ParameterizedTypeReference<List<PerformanceDTO>>
            LESSON_PERFORMANCES_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };

    private final RestClient restClient;
    private final HttpSession session;

    public List<TeacherLessonDTO> findTeacherLessons() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/teacher")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(TEACHER_LESSONS_TYPE_REFERENCE);
    }

    public List<StudentLessonsDTO> findStudentLessons() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/student")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(STUDENT_LESSONS_TYPE_REFERENCE);
    }

    public CreateLessonDTO createLesson(Long disciplineId, Long lessonTypeId,
                                        Date timetable, Time startTime,
                                        Time endTime) {
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/lessons")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateLessonDTO(disciplineId, lessonTypeId, timetable, startTime, endTime))
                    .retrieve()
                    .body(CreateLessonDTO.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    public List<PerformanceDTO> findLessonPerformances(Long id) {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/{id}", id)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(LESSON_PERFORMANCES_TYPE_REFERENCE);
    }

    public EditPerformanceDTO setPerformanceToStudent(Long id, Long userId, Long presenceId,
                                                  Long gradeId) {
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/lessons/{id}/grades", id)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new EditPerformanceDTO(userId, presenceId, gradeId))
                    .retrieve()
                    .body(EditPerformanceDTO.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }
}



