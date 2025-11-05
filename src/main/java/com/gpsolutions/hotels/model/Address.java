package com.gpsolutions.hotels.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "addresses")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer houseNumber;
    @Column(nullable = false)
    private String street;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false)
    private String country;
    @Column(nullable = false)
    private String postCode;

    @OneToOne(mappedBy = "address")
    private Hotel hotel;

    @Override
    public String toString(){
       return houseNumber + " " + street + ", " + city + ", " + postCode + ", " + country;
    }
}
