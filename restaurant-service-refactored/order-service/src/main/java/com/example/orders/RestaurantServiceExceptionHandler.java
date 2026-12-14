package com.example.orders;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Translates Restaurant Service integration failures into HTTP responses.
 */
@RestControllerAdvice
public class RestaurantServiceExceptionHandler {

    @ExceptionHandler(RestaurantServiceException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public String handleRestaurantServiceError(RestaurantServiceException exception) {
        return "Error: restaurant service is unavailable";
    }
}
