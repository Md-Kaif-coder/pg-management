package com.pgmanagement.repository;

import com.pgmanagement.entity.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {

    List<Property> findByCityIgnoreCase(String city);

    List<Property> findByNameContainingIgnoreCase(String name);

    @Query("""
    SELECT p FROM Property p
    WHERE LOWER(p.city) LIKE LOWER(CONCAT('%', :city, '%'))
    AND LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))
""")
    Page<Property> searchProperties(
            @Param("city") String city,
            @Param("name") String name,
            Pageable pageable
    );
}
