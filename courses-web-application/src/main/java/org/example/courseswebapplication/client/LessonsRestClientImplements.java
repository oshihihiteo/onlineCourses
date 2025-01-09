package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.CreateLessonDTO;
import org.example.courseswebapplication.entity.StudentLessonsDTO;
import org.example.courseswebapplication.entity.StudentOfGroupDTO;
import org.example.courseswebapplication.entity.TeacherLessonDTO;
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
public class LessonsRestClientImplements implements LessonsRestClient{
    private static final ParameterizedTypeReference<List<TeacherLessonDTO>>
            TEACHER_LESSONS_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<List<StudentLessonsDTO>>
            STUDENT_LESSONS_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<List<StudentOfGroupDTO>>
            STUDENTS_FOR_LESSONS_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    @Override
    public List<TeacherLessonDTO> findTeacherLessons() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/teacher")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(TEACHER_LESSONS_TYPE_REFERENCE);
    }

    @Override
    public List<StudentLessonsDTO> findStudentLessons(){
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/student")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(STUDENT_LESSONS_TYPE_REFERENCE);
    }

    @Override
    public CreateLessonDTO createLesson(Long disciplineId, Long lessonTypeId,
                                        Date timetable, Time startTime,
                                        Time endTime){
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/lessons")
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateLessonDTO(disciplineId, lessonTypeId, timetable, startTime, endTime))
                    .retrieve()
                    .body(CreateLessonDTO.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    @Override
    public List<StudentOfGroupDTO> findStudentsForLesson(Long id){
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/lessons/{id}", id)
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(STUDENTS_FOR_LESSONS_TYPE_REFERENCE);
    }
}


