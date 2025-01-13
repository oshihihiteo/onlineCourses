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
    public CoursesRestClient coursesRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new CoursesRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }
    @Bean
    public GroupRestClient groupRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new GroupRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public UserRestClient userRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new UserRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public DisciplinesRestClient disciplinesRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new DisciplinesRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public DisciplineRestClient disciplineRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new DisciplineRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

    @Bean
    public LessonsRestClient lessonsRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new LessonsRestClient(RestClient.builder()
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

    @Bean
    public PerformancesRestClient performancesRestClient(
            @Value("${courses.uri:http://localhost:8081}") String coursesBaseUri, HttpSession session) {
        return new PerformancesRestClient(RestClient.builder()
                .baseUrl(coursesBaseUri)
                .build(), session);
    }

}
