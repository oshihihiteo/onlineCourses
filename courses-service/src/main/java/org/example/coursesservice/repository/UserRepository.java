package org.example.coursesservice.repository;

import org.example.coursesservice.entity.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByLogin(String login);
    Optional<User> findByEmail(String email);

    @Query(value = "SELECT u.id, u.surname, u.name, u.patronymic from online_courses.users u " +
            "WHERE u.role_id = 2", nativeQuery = true)
    List<Object[]> findAllTeachers();
}
