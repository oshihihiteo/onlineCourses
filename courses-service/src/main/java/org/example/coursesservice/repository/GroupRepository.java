package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Group;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends CrudRepository<Group, Long> {
    Optional<Group> findByName(String name);

    @Query(value = "SELECT g.id AS group_id, g.name AS group_name " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.disciplines d ON l.discipline_id = d.id " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            WHERE d.id = :id GROUP by g.id" , nativeQuery = true)
    Number findGroupByDisciplineId(@Param("id") Long id);

    @Query(value = "SELECT g.id AS group_id, g.name AS group_name " +
            "            FROM online_courses.lessons l " +
            "            JOIN online_courses.groups g ON l.group_id = g.id " +
            "            WHERE l.id = :id GROUP by g.id" , nativeQuery = true)
    List<Object[]> findGroupByLessonId(@Param("id") Long id);
}
