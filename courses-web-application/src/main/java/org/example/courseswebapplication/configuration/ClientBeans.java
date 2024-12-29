package org.example.courseswebapplication.configuration;

import org.example.courseswebapplication.client.CoursesRestClient;
import org.example.courseswebapplication.client.DisciplineRestClientImplements;
import org.example.courseswebapplication.client.RestClientImplements;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientBeans {

    @Bean
    public RestClientImplements courseRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri) {
        return new RestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build());
    }

    @Bean
    public DisciplineRestClientImplements disciplineRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri) {
        return new DisciplineRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build());
    }
}
