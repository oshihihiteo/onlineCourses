package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Student;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentsRepository extends CrudRepository<Student, Long> {

    @Query(value = "SELECT s.id AS student_id  FROM online_courses.students s "+
    "            WHERE s.user_id = :id", nativeQuery = true)
    Number findByUserId(@Param("id") Long id);

    @Query(value = "SELECT u.id FROM online_courses.users u " +
            "JOIN online_courses.courses_requests cr ON cr.user_id=u.id " +
            "JOIN online_courses.courses c ON c.id= cr.course_id " +
            "WHERE c.id = :id", nativeQuery = true)
    Object[] findUsersForCourse(@Param("id") Long id);

}
