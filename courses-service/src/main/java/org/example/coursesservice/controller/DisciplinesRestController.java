package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.DisciplineService;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/disciplines")
public class DisciplinesRestController {

    private final DisciplineService disciplineService;
    private final UserService userService;

    @GetMapping
    public Iterable<Discipline> getAllDisciplines(){
        return this.disciplineService.findAllDisciplines();
    }

    @PostMapping()
    public ResponseEntity<DisciplineDTO> createDiscipline(@RequestBody CreateDisciplineDTO disciplineDTO) {
        DisciplineDTO createdDiscipline = disciplineService.createDiscipline(disciplineDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDiscipline);
    }

    @GetMapping("/teacher")
    public List<TeacherDisciplinesDTO> getDisciplinesByTeacher() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.findByLogin(username).get();
            List<TeacherDisciplinesDTO> disciplines = disciplineService.getDisciplinesByTeacher(user.getId());
            return disciplines;
    }
}
