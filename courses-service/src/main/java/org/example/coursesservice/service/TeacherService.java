package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.TeachersDTO;
import org.example.coursesservice.entity.Teacher;
import org.example.coursesservice.repository.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public List<TeachersDTO> findAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        teacherRepository.findAll().forEach(teachers::add); // Преобразуем Iterable в List

        return teachers.stream()
                .map(teacher -> {
                    if (teacher.getUserId() == null) {
                        throw new IllegalStateException("User is null for teacher ID: " + teacher.getId());
                    }
                    return new TeachersDTO(
                            teacher.getId(),
                            teacher.getUserId().getSurname() + " " +
                                    teacher.getUserId().getName() + " " +
                                    teacher.getUserId().getPatronymic()
                    );
                })
                .collect(Collectors.toList());
    }

}


