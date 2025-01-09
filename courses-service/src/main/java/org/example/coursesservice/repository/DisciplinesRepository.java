package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Discipline;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DisciplinesRepository extends CrudRepository<Discipline, Long> {
    @Query(value = "SELECT d.id AS discipline_id, d.name AS discipline_name, " +
            "d.study_hours AS discipline_study_hours, c.id AS course_id, c.name AS course_name, " +
            "u.surname AS teacher_surname, u.name AS teacher_name, " +
            "u.patronymic AS teacher_patronymic, t.id AS teacher_id, t.stage AS teacher_stage, " +
            "t.qualification AS teacher_qualification, t.specialization AS teacher_specialization " +
            "FROM online_courses.disciplines d " +
            "JOIN online_courses.courses c ON d.course_id = c.id " +
            "JOIN online_courses.teachers t ON d.teacher_id = t.id " +
            "JOIN online_courses.users u ON t.user_id = u.id " +
            "WHERE d.id = :id", nativeQuery = true)
    List<Object[]> findAboutDiscipline(@Param("id") Long id);


    @Query(value = "SELECT d.id AS discipline_id, d.name AS name FROM online_courses.disciplines d " +
            "JOIN online_courses.teachers t ON d.teacher_id = t.id " +
            "JOIN online_courses.users u ON t.user_id = u.id " +
            "WHERE u.id = :id", nativeQuery = true)
    List<Object[]> findDisciplinesByTeacher(@Param("id") Long id);

}
