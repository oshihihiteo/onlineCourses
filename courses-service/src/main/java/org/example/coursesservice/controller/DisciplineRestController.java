package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateOrEditDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDataDTO;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.service.DisciplinesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/disciplines/{id}")
public class DisciplineRestController {
    private final DisciplinesService disciplinesService;

    @GetMapping
    public DisciplineDataDTO getDiscipline(@PathVariable("id") Long id){return this.disciplinesService.findAboutDiscipline(id);}

    @PatchMapping
    public ResponseEntity<Void> editDiscipline(@PathVariable("id") Long id,
                                           @RequestBody CreateOrEditDisciplineDTO dto){
        Discipline discipline = this.disciplinesService.findDisciplineById(id)
                .orElseThrow(() -> new IllegalArgumentException("Discipline with id" + id + "not found."));
        this.disciplinesService.editDiscipline(discipline.getId(),
                dto.getName(),
                dto.getStudyHours(),
                dto.getUserId(),
                dto.getCourseId());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteDiscipline(@PathVariable("id") Long id){
        this.disciplinesService.deleteDiscipline(id);
        return ResponseEntity.noContent().build();
    }
}
