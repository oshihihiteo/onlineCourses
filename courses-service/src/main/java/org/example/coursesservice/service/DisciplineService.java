package org.example.coursesservice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateDisciplineDTO;
import org.example.coursesservice.DTO.DisciplineDTO;
import org.example.coursesservice.DTO.TeacherDisciplinesDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.example.coursesservice.entity.Teacher;
import org.example.coursesservice.repository.CourseRepository;
import org.example.coursesservice.repository.DisciplinesRepository;
import org.example.coursesservice.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DisciplineService implements DisciplineServiceInterface{
    private final DisciplinesRepository disciplinesRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    @Override
    public Iterable<Discipline> findAllDisciplines(){
        return this.disciplinesRepository.findAll();
    }

    @Override
    public Optional<Discipline> findDisciplineById(Long id){return this.disciplinesRepository.findById(id);}

    @Override
    public DisciplineDTO findAboutDiscipline(Long id) {
        List<Object[]> results = disciplinesRepository.findAboutDiscipline(id);
        if (results.isEmpty()) {
            throw new EntityNotFoundException("Discipline not found");
        }

        Object[] row = results.get(0);

        return new DisciplineDTO(
                ((Number) row[0]).longValue(),  // discipline_id
                (String) row[1],  // discipline_name
                (Integer) row[2],  // discipline_study_hours
                ((Number) row[3]).longValue(), // course_id
                (String) row[4],  // course_name
                ((Number) row[8]).longValue(), // teacher_id
                (String) row[5],  // teacher_surname
                (String) row[6],  // teacher_name
                (String) row[7],  // teacher_patronymic
                (String) row[10],  // teacher_qualification
                (String) row[11],  // teacher_specialization
                (Integer) row[9]   // teacher_stage
        );
    }


    @Override
public DisciplineDTO createDiscipline(CreateDisciplineDTO disciplineDTO) {
    Discipline discipline = new Discipline();
    discipline.setName(disciplineDTO.getName());
    discipline.setStudyHours(disciplineDTO.getStudyHours());

    // Найти преподавателя по ID
    Teacher teacher = teacherRepository.findById(disciplineDTO.getTeacherId())
            .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
    // Найти курс по ID
    Course course = courseRepository.findById(disciplineDTO.getCourseId())
            .orElseThrow(() -> new EntityNotFoundException("Course not found"));

    discipline.setTeacherId(teacher);
    discipline.setCourseId(course);

    // Сохранить дисциплину в базе
    Discipline savedDiscipline = disciplinesRepository.save(discipline);

    // Вернуть DTO, добавляя courseId и teacherId
    return new DisciplineDTO(
            savedDiscipline.getId(), // ID дисциплины
            savedDiscipline.getName(), // Название дисциплины
            savedDiscipline.getStudyHours(), // Количество часов
            savedDiscipline.getCourseId().getId(), // ID курса
            savedDiscipline.getCourseId().getName(), // Название курса
            savedDiscipline.getTeacherId().getId(), // ID преподавателя
            savedDiscipline.getTeacherId().getUserId().getSurname(), // Фамилия преподавателя
            savedDiscipline.getTeacherId().getUserId().getName(), // Имя преподавателя
            savedDiscipline.getTeacherId().getUserId().getPatronymic(), // Отчество преподавателя
            savedDiscipline.getTeacherId().getQualification(), // Квалификация преподавателя
            savedDiscipline.getTeacherId().getSpecialization(), // Специализация преподавателя
            savedDiscipline.getTeacherId().getStage() // Стаж преподавателя
    );
}
    @Override
    public void editDiscipline(Long id, String name, Integer studyHours, Long teacherId, Long courseId) {

        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow();
        Course course = courseRepository.findById(courseId).orElseThrow();

        this.disciplinesRepository.findById(id).ifPresentOrElse(discipline -> {
            discipline.setName(name);
            discipline.setStudyHours(studyHours);
            discipline.setTeacherId(teacher);
            discipline.setCourseId(course);
            this.courseRepository.save(course);
        }, () -> {throw new NoSuchElementException();});
    }
    @Override
    public void deleteDiscipline(Long id) {
        this.disciplinesRepository.deleteById(id);
    }

    @Override
    public List<TeacherDisciplinesDTO> getDisciplinesByTeacher(Long id) {
        // Получаем сырые данные из репозитория
        List<Object[]> rawResults = disciplinesRepository.findDisciplinesByTeacher(id);

        if (rawResults.isEmpty()) {
            throw new EntityNotFoundException("Discipline not found");
        }

        // Преобразуем сырые данные в список Discipline
        return rawResults.stream()
                .map(row ->  new TeacherDisciplinesDTO(
                        ((Number) row[0]).longValue(),
                        (String) row[1]
                )).collect(Collectors.toList());
    }

}

