package com.gpsolutions.hotels.dao;

import com.gpsolutions.hotels.model.Amenity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Long> {
    Amenity findByName(String name);
    List<Amenity> findAllByName(String name);
}
