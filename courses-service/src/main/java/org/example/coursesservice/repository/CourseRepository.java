package org.example.coursesservice.repository;

import org.example.coursesservice.DTO.CourseDTO;
import org.example.coursesservice.entity.Course;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends CrudRepository<Course, Long> {
    @Query(value = "SELECT c.id AS id, c.name AS name, c.description AS description, " +
            "c.price AS price, c.duration AS duration, " +
            "COALESCE(STRING_AGG(d.name, ', '), '') AS discipline " + // Используем COALESCE
            "FROM online_courses.courses c " +
            "LEFT JOIN online_courses.disciplines d ON c.id = d.course_id " +
            "WHERE c.id = :id " +
            "GROUP BY c.id", nativeQuery = true)
    List<Object[]> findAboutCourse(@Param("id") Long id);
}

