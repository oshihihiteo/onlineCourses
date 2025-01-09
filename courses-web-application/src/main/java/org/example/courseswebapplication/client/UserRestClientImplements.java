package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.UserProfileDTO;
import org.example.courseswebapplication.entity.UserRegistrationDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.sql.Date;
import java.util.List;

@RequiredArgsConstructor
public class UserRestClientImplements implements UserRestClient {
    private static final ParameterizedTypeReference<UserProfileDTO>
            USER_PROFILE_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private static final ParameterizedTypeReference<UserRegistrationDTO>
            USER_REGISTRATION_DTO_PARAMETERIZED_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};

    private final RestClient restClient;
    private final HttpSession session;

    @Override
    public UserProfileDTO getProfile() {
        String token = (String) session.getAttribute("token");
        return restClient
                .get()
                .uri("/restapi/profile")
                .header(HttpHeaders.AUTHORIZATION,"Bearer " + token)
                .retrieve()
                .body(USER_PROFILE_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }
    @Override
    public UserRegistrationDTO register(String name, String patronymic, String surname,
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
                    .body(new UserRegistrationDTO(name, patronymic, surname,
                            login, email, password, phoneNumber, passportSeries,
                            passportNumber, issuedBy, issuedDate,
                            region, city, street, houseNumber,
                            littera))
                    .retrieve()
                    .body(USER_REGISTRATION_DTO_PARAMETERIZED_TYPE_REFERENCE);
    }
}
