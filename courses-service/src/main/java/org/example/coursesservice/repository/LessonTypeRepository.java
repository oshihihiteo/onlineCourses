package org.example.coursesservice.repository;

import org.example.coursesservice.entity.LessonType;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface LessonTypeRepository extends CrudRepository<LessonType, Long> {
    Optional<LessonType> findByName(String name);
}
