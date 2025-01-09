package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.TeacherDisciplinesDTO;
import org.example.courseswebapplication.entity.TeachersDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequiredArgsConstructor
public class TeachersRestClientImplements implements TeachersRestClient{
    private static final ParameterizedTypeReference<List<TeachersDTO>>
            TEACHERS_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<List<TeacherDisciplinesDTO>>
            TEACHER_DISCIPLINES_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    @Override
    public List<TeachersDTO> getAllTeachers() {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/teachers")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(TEACHERS_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }
    @Override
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
