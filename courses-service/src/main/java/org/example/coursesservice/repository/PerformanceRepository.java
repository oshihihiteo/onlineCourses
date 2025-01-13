package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Performance;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PerformanceRepository extends CrudRepository<Performance, Long> {

    @Query(value = "SELECT p.user_id, p.presence_id, p.grade_id, " +
            "u.surname, u.name, u. patronymic, p.id FROM online_courses.performances p " +
            "JOIN online_courses.users u ON p.user_id = u.id " +
            "WHERE p.lesson_id = :id", nativeQuery = true)
    List<Object[]> findLessonPerformances(@Param("id")Long id);

    @Query(value = "SELECT p.id, p.grade_id, p.user_id, p.lesson_id, p.presence_id " +
            "FROM online_courses.performances p " +
            "WHERE p.user_id = :userId AND p.lesson_id = :lessonId", nativeQuery = true)
    Number findPerformancesByUserAndLessonIds(@Param("userId") Long userId,
                                                      @Param("lessonId") Long lessonId);

    @Query(value = "SELECT g.name, u.name, u.surname, u.patronymic, COALESCE(AVG(gr.grade), 0.0) AS average_grade, " +
            "    COUNT(CASE WHEN p.presence_id IN (2, 3) THEN 1 END) AS count_presence_2_3," +
            "    COUNT(CASE WHEN p.presence_id = 3 THEN 1 END) AS count_presence_3 " +
            "FROM online_courses.performances p " +
            "JOIN online_courses.users u ON u.id = p.user_id " +
            "JOIN online_courses.students s ON s.user_id = u.id " +
            "JOIN online_courses.groups g ON s.group_id = g.id " +
            "JOIN online_courses.lessons l ON p.lesson_id = l.id " +
            "JOIN online_courses.disciplines d ON d.id = l.discipline_id " +
            "LEFT JOIN online_courses.grades gr ON p.grade_id = gr.id " +
            "WHERE d.id = :disciplineId GROUP BY u.name, u.surname, u.patronymic, g.name", nativeQuery = true)
    List<Object[]> findPerformancesForDiscipline(@Param("disciplineId") Long disciplineId);

}
