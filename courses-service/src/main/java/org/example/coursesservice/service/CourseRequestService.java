package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateCourseRequestDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.CourseRequest;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.repository.CourseRepository;
import org.example.coursesservice.repository.CourseRequestRepository;
import org.example.coursesservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseRequestService {

    private final CourseRequestRepository courseRequestRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public CourseRequest createCourseRequest(CreateCourseRequestDTO dto){
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return this.courseRequestRepository.save(new CourseRequest(null, user, course));
    }

}
