package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.DisciplinePerformanceDTO;
import org.example.coursesservice.service.PerformanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/performances")
public class PerformancesRestController {

    private final PerformanceService performanceService;

    @GetMapping("/{id}")
    public List<DisciplinePerformanceDTO> getDisciplinePerformances
            (@PathVariable Long id){
        List<DisciplinePerformanceDTO> performance =
                performanceService.findDisciplinePerformances(id);
        return performance;
    }
}
