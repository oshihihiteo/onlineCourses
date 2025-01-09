package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.payload.EditCoursePayload;
import org.example.coursesservice.service.DisciplineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/disciplines/{id}")
public class DisciplineRestController {
    private final DisciplineService disciplineService;

    @GetMapping
    public DisciplineDTO getDiscipline(@PathVariable("id") Long id){return this.disciplineService.findAboutDiscipline(id);}

    @PatchMapping
    public ResponseEntity<Void> editDiscipline(@PathVariable("id") Long id,
                                           @RequestBody CreateDisciplineDTO dto){
        Discipline discipline = this.disciplineService.findDisciplineById(id)
                .orElseThrow(() -> new IllegalArgumentException(""));
        this.disciplineService.editDiscipline(discipline.getId(),
                dto.getName(),
                dto.getStudyHours(),
                dto.getTeacherId(),
                dto.getCourseId());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteDiscipline(@PathVariable("id") Long id){
        this.disciplineService.deleteDiscipline(id);
        return ResponseEntity.noContent().build();
    }
}
