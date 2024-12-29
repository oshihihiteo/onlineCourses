package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DisciplineRepository extends CrudRepository<Discipline, Long> {

    @Query(value = "SELECT c.id AS courseId, c.name AS courseName, d.name AS disciplineName " +
            "FROM online_courses.courses c " +
            "JOIN online_courses.disciplines d ON c.id = d.course_id " +
            "WHERE c.id = :courseId", nativeQuery = true)
    List<Object[]> findDisciplinesByCourseId(@Param("courseId") Long courseId);
}

