package org.example.coursesservice.repository;

import org.example.coursesservice.entity.Address;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface AddressRepository extends CrudRepository<Address, Long> {

    @Query(value = "SELECT a.id FROM online_courses.addresses a WHERE " +
            "a.region = :region AND a.city = :city AND a.street = :street AND " +
            "a.house_number = :houseNumber AND a.littera = :littera", nativeQuery = true)
    Number findId(@Param("region") String region, @Param("city") String city,
                  @Param("street") String street, @Param("houseNumber") Integer houseNumber,
                  @Param("littera") String littera);
}
