package org.example.courseswebapplication.client;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.entity.Course;
import org.example.courseswebapplication.entity.CourseDTO;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@RequiredArgsConstructor
public class CourseRestClientImplements implements  CourseRestClient{
    private static final ParameterizedTypeReference<CourseDTO>
            COURSE_TYPE_REFERENCE = new ParameterizedTypeReference<>() {};
    private final RestClient restClient;

    @Override
    public CourseDTO findAboutCourses(Long id) {
        return restClient
                .get()
                .uri("/restapi/courses/{id}", id)
                .retrieve()
                .body(COURSE_TYPE_REFERENCE);
        }
    }

