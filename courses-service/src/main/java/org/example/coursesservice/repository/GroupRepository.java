package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Group;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends CrudRepository<Group, Long> {
    Optional<Group> findByName(String name);

    @Query(value = "SELECT g.id, g.name " +
            "            FROM online_courses.groups g " +
            "            JOIN online_courses.students s ON s.group_id = g.id " +
            "            JOIN online_courses.users u ON u.id = s.user_id " +
            "            JOIN online_courses.courses_requests cr ON cr.user_id = u.id " +
            "            JOIN online_courses.courses c ON c.id = cr.course_id " +
            "            JOIN online_courses.disciplines d ON d.course_id = c.id " +
            "            WHERE d.id = :id GROUP by g.id " , nativeQuery = true)
    Number findGroupByDisciplineId(@Param("id") Long id);

//    @Query(value = "SELECT g.id AS group_id, g.name AS group_name " +
//            "            FROM online_courses.lessons l " +
//            "            JOIN online_courses.groups g ON l.group_id = g.id " +
//            "            WHERE l.id = :id GROUP by g.id" , nativeQuery = true)
//    List<Object[]> findGroupByLessonId(@Param("id") Long id);
}
