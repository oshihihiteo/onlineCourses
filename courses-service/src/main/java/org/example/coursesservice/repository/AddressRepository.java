package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address, Long> {
}
