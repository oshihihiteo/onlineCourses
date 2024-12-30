package org.example.coursesservice.repository;

import org.example.coursesservice.DTO.CourseDTO;
import org.example.coursesservice.entity.Course;
import org.example.coursesservice.entity.Discipline;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DisciplineRepository extends CrudRepository<Discipline, Long> {
}

