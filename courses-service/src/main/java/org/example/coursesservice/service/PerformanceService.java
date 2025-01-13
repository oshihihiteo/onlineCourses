package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.DisciplinePerformanceDTO;
import org.example.coursesservice.DTO.EditPerformanceDTO;
import org.example.coursesservice.DTO.PerformanceDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.entity.*;
import org.example.coursesservice.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerformanceService {

    private final GradesRepository gradesRepository;
    private final PerformanceRepository performanceRepository;
    private final StudentsRepository studentsRepository;
    private final LessonRepository lessonRepository;
    private final PresenceRepository presenceRepository;
    private final UserRepository userRepository;

    public List<PerformanceDTO> findLessonPerformances(Long id) {
        List<Object[]> results = performanceRepository.findLessonPerformances(id);
        return results.stream()
                .map(row -> new PerformanceDTO(
                        ((Number) row[0]).longValue(),
                        row[1] != null ? ((Number) row[1]).longValue() : null,
                        row[2] != null ? ((Number) row[2]).longValue() : null,
                        row[3] + " " + row[4] + " " + row[5],
                        ((Number) row[6]).longValue()
                )).collect(Collectors.toList());
    }


    public EditPerformanceDTO setPerformance(Long id, EditPerformanceDTO dto) {
        Long performanceId = performanceRepository.
                findPerformancesByUserAndLessonIds(dto.getUserId(), id).longValue();
        final Grade[] grade = {null}; // Используем массив для хранения значения
        if (dto.getGradeId() != null){
            grade[0] = this.gradesRepository.findById(dto.getGradeId())
                    .orElseThrow(() -> new EntityNotFoundException("Grade not found"));
        }
            Presence presence = this.presenceRepository.findById(dto.getPresenceId())
                    .orElseThrow(() -> new EntityNotFoundException("Presence not found"));

        this.performanceRepository.findById(performanceId).ifPresentOrElse(performance -> {
            performance.setGrade(grade[0]);
            performance.setPresence(presence);
            this.performanceRepository.save(performance);
        }, () -> {throw new NoSuchElementException();});
        return dto;
    }

    public List<DisciplinePerformanceDTO> findDisciplinePerformances(Long disciplineId){
        List<Object[]> results = performanceRepository.findPerformancesForDiscipline(disciplineId);
        return results.stream()
                .map(row -> new DisciplinePerformanceDTO(
                        (String) row[0],
                        row[2] + " " + row[1] + " " + row[3],
                        ((Number) row[4]).floatValue(),
                        ((Number) row[5]).longValue(),
                        ((Number) row[6]).longValue()
                )).collect(Collectors.toList());
    }
}
