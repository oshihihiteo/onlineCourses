package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.CreateOrEditDisciplineDTO;
import org.example.courseswebapplication.entity.Discipline;
import org.example.courseswebapplication.entity.TeacherDisciplinesDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class DisciplinesRestClient{
    private static final ParameterizedTypeReference<Iterable<Discipline>>
            DISCIPLINES_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<CreateOrEditDisciplineDTO>
            CREATE_DISCIPLINE_DTO_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<List<TeacherDisciplinesDTO>>
            TEACHER_DISCIPLINES_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};


    private final RestClient restClient;
    private final HttpSession session;

    public Iterable<Discipline> findAllDisciplines() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/disciplines")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(DISCIPLINES_TYPE_REFERENCE);
    }

    public CreateOrEditDisciplineDTO createDiscipline(String name, Integer studyHours, Long userId, Long courseId) {
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/disciplines")
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateOrEditDisciplineDTO(name, studyHours, userId, courseId))
                    .retrieve()
                    .body(CreateOrEditDisciplineDTO.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    public List<TeacherDisciplinesDTO> getDisciplinesByTeacher(){
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/disciplines/teacher")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(TEACHER_DISCIPLINES_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }
}

