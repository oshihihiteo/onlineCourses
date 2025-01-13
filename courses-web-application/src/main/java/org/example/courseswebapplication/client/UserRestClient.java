package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.*;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.sql.Date;
import java.util.List;

@RequiredArgsConstructor
public class UserRestClient {
    private static final ParameterizedTypeReference<UserProfileDTO>
            USER_PROFILE_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };
    private static final ParameterizedTypeReference<UserDataDTO>
            USER_REGISTRATION_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };
    private static final ParameterizedTypeReference<List<TeacherDTO>>
            TEACHERS_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {
    };

    private final RestClient restClient;
    private final HttpSession session;

    public UserToken authenticate(String login, String password) {

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("login", login);
        body.add("password", password);

        return restClient
                .post()
                .uri("/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED) // Указываем тип контента
                .body(body) // Передаем данные формы
                .retrieve()
                .body(UserToken.class); // Преобразуем ответ в объект

    }

    public UserProfileDTO getProfile() {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/profile")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(USER_PROFILE_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }

    public UserDataDTO register(String name, String patronymic, String surname,
                                String login, String email, String password,
                                String phoneNumber, String passportSeries,
                                String passportNumber, String issuedBy, Date issuedDate,
                                String region, String city, String street, Integer houseNumber,
                                String littera) {
        String token = (String) session.getAttribute("token");
        return restClient
                .post()
                .uri("/register")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new UserDataDTO(name, patronymic, surname,
                        login, email, password, phoneNumber, passportSeries,
                        passportNumber, issuedBy, issuedDate,
                        region, city, street, houseNumber,
                        littera))
                .retrieve()
                .body(USER_REGISTRATION_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }

    public List<TeacherDTO> getAllTeachers() {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/teachers")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(TEACHERS_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }

    public void editUser(String name, String patronymic, String surname,
                                String login, String email, String password,
                                String phoneNumber, String passportSeries,
                                String passportNumber, String issuedBy, Date issuedDate,
                                String region, String city, String street, Integer houseNumber,
                                String littera) {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .patch()
                    .uri("/profile")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new UserDataDTO(name, patronymic, surname,
                            login, email, password, phoneNumber, passportSeries,
                            passportNumber, issuedBy, issuedDate,
                            region, city, street, houseNumber,
                            littera))
                    .retrieve()
                    .toBodilessEntity();
        } catch (
                HttpClientErrorException.BadRequest exception) {
            ProblemDetail problemDetail = exception.getResponseBodyAs(ProblemDetail.class);
            throw new BadRequestException((List<String>) problemDetail.getProperties().get("errors"));
        }
    }

    public UserDataDTO getUserAllData() {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/alldata")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(USER_REGISTRATION_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }

    public void deleteUser() {
        String token = (String) session.getAttribute("token");
        try {
            this.restClient
                    .delete()
                    .uri("/profile")
                    .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound exception) {
            throw new IllegalArgumentException(exception);
        }
    }
}