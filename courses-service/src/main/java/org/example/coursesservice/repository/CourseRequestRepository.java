package org.example.coursesservice.repository;

import org.example.coursesservice.entity.CourseRequest;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRequestRepository extends CrudRepository<CourseRequest, Long> {


}
