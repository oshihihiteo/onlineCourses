package org.example.courseswebapplication.configuration;

import jakarta.servlet.http.HttpSession;
import org.example.courseswebapplication.client.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBeans {

    @Bean
    public CoursesRestClientImplements coursesRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new CoursesRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public AuthRestClientImplements authRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new AuthRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

}
