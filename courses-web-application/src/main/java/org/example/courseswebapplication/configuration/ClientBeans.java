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

    @Bean
    public UserRestClientImplements userRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new UserRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public DisciplinesRestClientImplements disciplinesRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new DisciplinesRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public DisciplineRestClientImplements disciplineRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new DisciplineRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public TeachersRestClientImplements teachersRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new TeachersRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public LessonsRestClientImplements lessonsRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new LessonsRestClientImplements(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public LessonTypeRestClient lessonsTypeRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new LessonTypeRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

}
