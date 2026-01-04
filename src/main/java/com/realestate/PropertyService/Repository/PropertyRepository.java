package com.realestate.PropertyService.Repository;

import com.realestate.PropertyService.Entities.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long>{

    @Query(value = "SELECT * FROM realestate_property.property", nativeQuery = true)
    List<Property> getAllProperties();
}
