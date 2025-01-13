package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Grade;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.RequestParam;

public interface GradesRepository extends CrudRepository<Grade, Long> {

    @Query(value = "SELECT g.id FROM online_courses.grades g " +
    "WHERE g.grade = :grade", nativeQuery = true)
    Number findByGrade(@Param("grade") Long grade);
}
