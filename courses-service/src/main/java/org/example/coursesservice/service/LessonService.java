package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateLessonDTO;
import org.example.coursesservice.DTO.StudentLessonsDTO;
import org.example.coursesservice.DTO.StudentOfGroupDTO;
import org.example.coursesservice.DTO.TeacherLessonDTO;
import org.example.coursesservice.entity.*;
import org.example.coursesservice.repository.*;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonService{
    private final LessonRepository lessonRepository;
    private final LessonTypeRepository lessonTypeRepository;
    private final GroupRepository groupRepository;
    private final DisciplinesRepository disciplinesRepository;
    private final UserRepository userRepository;
    private final PerformanceRepository performanceRepository;

    public List<TeacherLessonDTO> getTeacherLessons(Long userId) {
        List<Object[]> results = lessonRepository.findTeacherLessons(userId);

        return results.stream().map(row -> new TeacherLessonDTO(
                (String) row[0],
                (String) row[1],
                (String) row[2],
                ((Number) row[3]).longValue(),
                (Date) row[4],
                (Time) row[5],
                (Time) row[6],
                (String) row[7]
        )).collect(Collectors.toList());
    }

    public List<StudentLessonsDTO> findStudentLessons(Long userId){
        List<Object[]> results = lessonRepository.findStudentLessons(userId);

        return results.stream().map(row -> new StudentLessonsDTO(
                (String) row[0],
                (String) row[1],
                (Date) row[2],
                (Time) row[3],
                (Time) row[4],
                row[5] + " " + row[6] + " " + row[7]
        )).collect(Collectors.toList());
    }
    public Lesson createLesson(CreateLessonDTO dto){
        LessonType lessonType = lessonTypeRepository.findById(dto.getLessonTypeId())
                .orElseThrow(() -> new EntityNotFoundException("LessonType not found"));
        Number groupId = groupRepository.findGroupByDisciplineId(dto.getDisciplineId());
        Group group = groupRepository.findById(groupId.longValue())
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));
        Discipline discipline = disciplinesRepository.findById(dto.getDisciplineId())
                .orElseThrow(() -> new EntityNotFoundException("Discipline not found"));
        Lesson lesson = new Lesson(null, dto.getStartTime(), dto.getEndTime(),
                dto.getTimetable(), lessonType, group, discipline);
        Lesson savedLesson = this.lessonRepository.save(lesson);

        List<Object[]> results = lessonRepository.findStudentsForLesson(savedLesson.getId());
        for (Object[] userObjects: results){
            User user = userRepository.findById(((Number) userObjects[0]).longValue())
                    .orElseThrow(() -> new EntityNotFoundException("User not found"));
            Performance performance = new Performance(
                    null,
                    null,
                    user,
                    lesson,
                    null
            );
            this.performanceRepository.save(performance);
        }
        return savedLesson;
    }

    public List<StudentOfGroupDTO> findStudentsForLessons(Long id) {
        List<Object[]> results = lessonRepository.findStudentsForLesson(id);

        return results.stream().map(row -> new StudentOfGroupDTO(
                ((Number) row[0]).longValue(),
                row[2] + " " + row[1] + " " + row[3],
                (String) row[4]
        )).collect(Collectors.toList());
    }
}
