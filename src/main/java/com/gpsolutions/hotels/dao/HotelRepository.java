package com.gpsolutions.hotels.dao;

import com.gpsolutions.hotels.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findAllByName(String name);
    List<Hotel> findAllByBrand(String brand);

    @Query("select h from Hotel as h join fetch Address as a on h.address.id=a.id where a.city = :city")
    List<Hotel> findAllByCity(@Param("city") String city);

    @Query("select h from Hotel as h join fetch Address as a on h.address.id=a.id where a.country = :country")
    List<Hotel> findAllByCountry(@Param("country") String country);
}
