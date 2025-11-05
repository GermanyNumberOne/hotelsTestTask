package com.gpsolutions.hotels.dto;

import lombok.Data;

import java.sql.Time;
import java.time.LocalTime;

@Data
public class ArrivalTimeDto {
    private LocalTime checkIn;
    private LocalTime checkOut;
}
