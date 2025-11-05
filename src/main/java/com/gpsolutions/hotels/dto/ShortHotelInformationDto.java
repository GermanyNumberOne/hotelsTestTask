package com.gpsolutions.hotels.dto;

import lombok.Data;

@Data
public class ShortHotelInformationDto {
    private Long id;
    private String name;
    private String description;
    private String address;
    private String phone;
}
