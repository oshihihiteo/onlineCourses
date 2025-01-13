package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Presence;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PresenceRepository extends CrudRepository<Presence, Long> {
}
