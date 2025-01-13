package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Lesson;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends CrudRepository<Lesson, Long> {

    @Query(value = "SELECT c.name, d.name, lt.name,l.id, l.date, " +
            "                        l.start_time, l.end_time, g.name " +
            "                        FROM online_courses.lessons l " +
            "                        JOIN online_courses.disciplines d ON l.discipline_id = d.id " +
            "                        JOIN online_courses.courses c ON d.course_id = c.id " +
            "                        JOIN online_courses.lesson_types lt ON l.lesson_type_id = lt.id " +
            "                        JOIN online_courses.users u ON d.user_id = u.id " +
            "                        JOIN online_courses.groups g ON l.group_id = g.id " +
            "                        WHERE u.id = :id ORDER BY l.start_time", nativeQuery = true)
    List<Object[]> findTeacherLessons(@Param("id") Long id);

    @Query(value = "SELECT d.name, lt.name, l.date, l.start_time, l.end_time, " +
            "                        teacher.name, teacher.surname, teacher.patronymic " +
            "                        FROM online_courses.lessons l " +
            "                        JOIN online_courses.disciplines d ON l.discipline_id = d.id " +
            "                        JOIN online_courses.lesson_types lt ON l.lesson_type_id = lt.id " +
            "                        JOIN online_courses.groups g ON l.group_id = g.id " +
            "                        JOIN online_courses.students s ON s.group_id = g.id " +
            "                        JOIN online_courses.users u ON s.user_id = u.id " +
            "                        JOIN online_courses.users teacher ON d.user_id = teacher.id " +
            "                        WHERE u.id = :id ORDER BY l.start_time" , nativeQuery = true)
    List<Object[]> findStudentLessons(@Param("id") Long id);

    @Query(value = "SELECT u.id AS user_id, u.name AS user_name, u.surname AS user_surname, " +
            "            u.patronymic AS user_patronymic, g.name AS group_name " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            JOIN online_courses.students s ON s.group_id = g.id " +
            "            JOIN online_courses.users u ON s.user_id = u.id " +
            "            WHERE l.id = :id" , nativeQuery = true)
    List<Object[]> findStudentsForLesson(@Param("id") Long id);
}
