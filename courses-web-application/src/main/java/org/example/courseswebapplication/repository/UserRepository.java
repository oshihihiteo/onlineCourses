package org.example.courseswebapplication.repository;

import org.example.courseswebapplication.entity.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
