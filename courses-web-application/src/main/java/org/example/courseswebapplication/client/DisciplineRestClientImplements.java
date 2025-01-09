package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.CreateDisciplineDTO;
import org.example.courseswebapplication.entity.Discipline;
import org.example.courseswebapplication.entity.DisciplineDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class DisciplineRestClientImplements implements DisciplineRestClient {

    private static final ParameterizedTypeReference<DisciplineDTO>
            DISCIPLINE_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    @Override
    public DisciplineDTO findAboutDiscipline(Long id) {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/disciplines/{id}", id)
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(DISCIPLINE_TYPE_REFERENCE);
    }

    @Override
    public void editDiscipline(Long id, String name, Integer studyHours, Long teacherId, Long coursesId) {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .patch()
                    .uri("/restapi/disciplines/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new CreateDisciplineDTO(name, studyHours, teacherId, coursesId))
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    @Override
    public void deleteDiscipline(Long id) {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .delete()
                    .uri("/restapi/disciplines/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound exception) {
            throw new IllegalArgumentException(exception);
        }
    }
    @Override
    public Optional<DisciplineDTO> findDisciplineById(Long id) {
        String token = (String) session.getAttribute("token");
        try {
            return Optional.ofNullable(this.restClient.get()
                    .uri("/restapi/disciplines/{id}", id)
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .body(DisciplineDTO.class));
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }

}
