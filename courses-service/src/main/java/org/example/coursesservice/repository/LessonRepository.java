package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Lesson;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends CrudRepository<Lesson, Long> {

    @Query(value = "SELECT c.id AS course_id, c.name AS course_name, " +
            "            d.id AS discipline_id, d.name AS discipline_name, lt.id AS lesson_type_id, " +
            "            lt.name AS lesson_type_name, t.id AS timetable_id, t.date AS timetable_date, " +
            "            l.start_time AS lesson_start_time, l.end_time AS lesson_end_time, tchr.id AS teacher_id, " +
            "            u.id AS user_id, g.id AS group_id, g.name AS group_name, l.id AS lesson_id " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.disciplines d ON l.discipline_id = d.id " +
            "            JOIN online_courses.courses c ON d.course_id = c.id " +
            "            JOIN online_courses.lesson_types lt ON l.lesson_type_id = lt.id " +
            "            JOIN online_courses.timetables t ON l.timetable_id = t.id " +
            "            JOIN online_courses.teachers tchr ON d.teacher_id = tchr.id " +
            "            JOIN online_courses.users u ON tchr.user_id = u.id " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            WHERE u.id = :id ORDER BY l.start_time" , nativeQuery = true)
    List<Object[]> findTeacherLessons(@Param("id") Long id);

    @Query(value = "SELECT d.name AS discipline_name, " +
            "            lt.name AS lesson_type_name, t.date AS timetable_date, " +
            "            l.start_time AS lesson_start_time, l.end_time AS lesson_end_time, " +
            "            teacher.name AS teacher_name, teacher.surname AS teacher_surname, teacher.patronymic AS teacher_patronymic " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.disciplines d ON l.discipline_id = d.id " +
            "            JOIN online_courses.lesson_types lt ON l.lesson_type_id = lt.id " +
            "            JOIN online_courses.timetables t ON l.timetable_id = t.id " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            JOIN online_courses.students s ON s.group_id = g.id " +
            "            JOIN online_courses.users u ON s.user_id = u.id " +
            "            JOIN online_courses.teachers tch ON d.teacher_id = tch.id " +
            "            JOIN online_courses.users teacher ON tch.user_id = teacher.id " +
            "            WHERE u.id = :id ORDER BY l.start_time" , nativeQuery = true)
    List<Object[]> findStudentLessons(@Param("id") Long id);

    @Query(value = "SELECT s.id AS student_id, u.name AS user_name, u.surname AS user_surname, " +
            "            u.patronymic AS user_patronymic, g.name AS group_name " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            JOIN online_courses.students s ON s.group_id = g.id " +
            "            JOIN online_courses.users u ON s.user_id = u.id " +
            "            WHERE l.id = :id" , nativeQuery = true)
    List<Object[]> findStudentsForLesson(@Param("id") Long id);
}
