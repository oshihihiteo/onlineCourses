package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.CreateDisciplineDTO;
import org.example.courseswebapplication.entity.Discipline;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class DisciplinesRestClientImplements implements DisciplinesRestClient{
    private static final ParameterizedTypeReference<Iterable<Discipline>>
            DISCIPLINES_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<CreateDisciplineDTO>
            CREATE_DISCIPLINE_DTO_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};


    private final RestClient restClient;
    private final HttpSession session;

    @Override
    public Iterable<Discipline> findAllDisciplines() {
        String token = (String) session.getAttribute("token");

        return this.restClient
                .get()
                .uri("/restapi/disciplines")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(DISCIPLINES_TYPE_REFERENCE);
    }

    @Override
    public CreateDisciplineDTO createDiscipline(String name, Integer studyHours, Long teacherId, Long courseId) {
        String token = (String) session.getAttribute("token");
        try {
            return this.restClient
                    .post()
                    .uri("/restapi/disciplines")
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateDisciplineDTO(name, studyHours, teacherId, courseId))
                    .retrieve()
                    .body(CreateDisciplineDTO.class);
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }
}

