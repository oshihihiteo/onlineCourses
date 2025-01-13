package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateOrEditDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDataDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.repository.CourseRepository;
import org.example.coursesservice.repository.DisciplinesRepository;
import org.example.coursesservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DisciplinesService {

    private final DisciplinesRepository disciplinesRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public Iterable<Discipline> findAllDisciplines(){
        return this.disciplinesRepository.findAll();
    }

    public Optional<Discipline> findDisciplineById(Long id){return this.disciplinesRepository.findById(id);}

    public DisciplineDataDTO findAboutDiscipline(Long id) {
        List<Object[]> results = disciplinesRepository.findAboutDiscipline(id);
        if (results.isEmpty()) {
            throw new EntityNotFoundException("Discipline not found");
        }
        Object[] row = results.get(0);

        return new DisciplineDataDTO(
                (String) row[0],
                (Integer) row[1],
                (String) row[2],
                (String) row[3],
                (String) row[4],
                (String) row[5]
        );
    }


public Discipline createDiscipline(CreateOrEditDisciplineDTO disciplineDTO) {

    User user = userRepository.findById(disciplineDTO.getUserId())
            .orElseThrow(() -> new EntityNotFoundException("User not found"));

    Course course = courseRepository.findById(disciplineDTO.getCourseId())
            .orElseThrow(() -> new EntityNotFoundException("Course not found"));

    Discipline discipline = new Discipline();

    discipline.setName(disciplineDTO.getName());
    discipline.setStudyHours(disciplineDTO.getStudyHours());
    discipline.setUser(user);
    discipline.setCourse(course);

    Discipline savedDiscipline = disciplinesRepository.save(discipline);

    return savedDiscipline;
}

    public void editDiscipline(Long id, String name, Integer studyHours, Long userId, Long courseId) {

        User user = userRepository.findById(userId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        this.disciplinesRepository.findById(id).ifPresentOrElse(discipline -> {
            discipline.setName(name);
            discipline.setStudyHours(studyHours);
            discipline.setUser(user);
            discipline.setCourse(course);
            this.courseRepository.save(course);
        }, () -> {throw new NoSuchElementException();});
    }

    public void deleteDiscipline(Long id) {
        this.disciplinesRepository.deleteById(id);
    }

    public List<TeacherDisciplinesDTO> getDisciplinesByTeacher(Long id) {

        List<Object[]> rawResults = disciplinesRepository.findDisciplinesByTeacher(id);

        if (rawResults.isEmpty()) {
            throw new EntityNotFoundException("Discipline not found");
        }

        return rawResults.stream()
                .map(row ->  new TeacherDisciplinesDTO(
                        ((Number) row[0]).longValue(),
                        (String) row[1]
                )).collect(Collectors.toList());
    }
}

