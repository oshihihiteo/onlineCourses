package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Timetable;
import org.springframework.data.repository.CrudRepository;

import java.sql.Date;
import java.util.Optional;

public interface TimetableRepository extends CrudRepository<Timetable, Long> {
    Optional<Timetable> findByDate(Date date);
}
