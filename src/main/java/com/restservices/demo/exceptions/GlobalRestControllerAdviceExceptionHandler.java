package com.restservices.demo.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

// @RestControllerAdvice 
public class GlobalRestControllerAdviceExceptionHandler {
    
    @ExceptionHandler(UserNameNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public CustomErrorDetails userNameNotFoundException(UserNameNotFoundException ex, WebRequest request){
        return new CustomErrorDetails(LocalDateTime.now(), "From RestC", request.getDescription(false));
    }
}
