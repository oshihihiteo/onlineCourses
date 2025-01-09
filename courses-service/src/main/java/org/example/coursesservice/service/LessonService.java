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
public class LessonService implements LessonServiceInterface{
    private final LessonRepository lessonRepository;
    private final LessonTypeRepository lessonTypeRepository;
    private final TimetableRepository timetableRepository;
    private final GroupRepository groupRepository;
    private final DisciplinesRepository disciplinesRepository;

    public List<TeacherLessonDTO> getTeacherLessons(Long userId) {
        List<Object[]> results = lessonRepository.findTeacherLessons(userId);

        return results.stream().map(row -> new TeacherLessonDTO(
                ((Number) row[0]).longValue(),  // course_id
                (String) row[1],  // course_name
                ((Number) row[2]).longValue(),  // discipline_id
                (String) row[3],  // discipline_name
                ((Number) row[4]).longValue(),  // lesson_type_id
                (String) row[5],  // lesson_type_name
                ((Number) row[6]).longValue(),  // timetable_id
                (Date) row[7],  // timetable_date
                (Time) row[8],  // lesson_start_time
                (Time) row[9],  // lesson_end_time
                ((Number) row[10]).longValue(), // teacher_id
                ((Number) row[11]).longValue(),  // user_id
                ((Number) row[12]).longValue(),
                (String) row[13],
                ((Number) row[14]).longValue()
        )).collect(Collectors.toList());
    }

    @Override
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
    @Override
    public Lesson createLesson(CreateLessonDTO dto){
        LessonType lessonType = lessonTypeRepository.findById(dto.getLessonTypeId())
                .orElseThrow(() -> new EntityNotFoundException("LessonTypeNotFound not found"));
        Optional<Timetable> existingTimetable = timetableRepository.findByDate(dto.getTimetable());
        Timetable timetable = existingTimetable.orElseGet(() -> timetableRepository.save(new Timetable(null, (Date) dto.getTimetable())));
        Number n = groupRepository.findGroupByDisciplineId(dto.getDisciplineId());
        Group group = groupRepository.findById(n.longValue()).get();
        Discipline discipline = disciplinesRepository.findById(dto.getDisciplineId())
                .orElseThrow(() -> new EntityNotFoundException("Discipline not found"));
        Lesson lesson = new Lesson(null, (Time) dto.getStartTime(), (Time) dto.getEndTime(),
                lessonType, timetable, group, discipline);

        return this.lessonRepository.save(lesson);
    }

    @Override
    public List<StudentOfGroupDTO> findStudentsForLessons(Long id) {
        List<Object[]> results = lessonRepository.findStudentsForLesson(id);

        return results.stream().map(row -> new StudentOfGroupDTO(
                ((Number) row[0]).longValue(),
                row[2] + " " + row[1] + " " + row[3],
                (String) row[4]
        )).collect(Collectors.toList());
    }
}
