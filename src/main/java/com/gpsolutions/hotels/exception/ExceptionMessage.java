package com.gpsolutions.hotels.exception;

import java.time.LocalTime;

public record ExceptionMessage(String message, LocalTime time, Integer statusCode, String description) {}
