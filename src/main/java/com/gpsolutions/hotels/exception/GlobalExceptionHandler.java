package com.gpsolutions.hotels.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalTime;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ExceptionMessage internalServerError(Exception e, WebRequest webRequest){
        log.debug(e.getMessage());

        return new ExceptionMessage(
                e.getMessage(),
                LocalTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                webRequest.getDescription(false)
        );
    }

    @ExceptionHandler(InvalidInputDataException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionMessage invaInputDataError(InvalidInputDataException e, WebRequest webRequest){
        log.debug(e.getMessage());
        return new ExceptionMessage(
                e.getMessage(),
                LocalTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                webRequest.getDescription(false)
        );
    }

    @ExceptionHandler(NoParametersSpecifiedException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ExceptionMessage noParametersSpecifiedError(NoParametersSpecifiedException e, WebRequest webRequest){
        log.debug(e.getMessage());
        return new ExceptionMessage(
                e.getMessage(),
                LocalTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                webRequest.getDescription(false)
        );
    }
}
