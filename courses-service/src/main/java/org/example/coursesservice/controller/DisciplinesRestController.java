package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateOrEditDisciplineDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.DisciplinesService;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/disciplines")
public class DisciplinesRestController {

    private final DisciplinesService disciplineService;
    private final UserService userService;

    @GetMapping
    public Iterable<Discipline> getAllDisciplines(){
        return this.disciplineService.findAllDisciplines();
    }

    @PostMapping()
    public ResponseEntity<Discipline> createDiscipline(@RequestBody CreateOrEditDisciplineDTO disciplineDTO) {
        Discipline createdDiscipline = disciplineService.createDiscipline(disciplineDTO);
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
