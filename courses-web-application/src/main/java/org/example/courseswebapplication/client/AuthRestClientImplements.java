package org.example.courseswebapplication.client;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.UserToken;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class AuthRestClientImplements implements AuthRestClient{
    private final RestClient restClient;
    private final HttpSession session;

    //Базовые методы для всех юзеров
    public UserToken authenticate(String username, String password) {

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("username", username);
        body.add("password", password);

        return restClient
                .post()
                .uri("/login")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED) // Указываем тип контента
                .body(body) // Передаем данные формы
                .retrieve()
                .body(UserToken.class); // Преобразуем ответ в объект

    }

}
