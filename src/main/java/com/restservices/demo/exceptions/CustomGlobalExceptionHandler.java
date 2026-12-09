package com.restservices.demo.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import jakarta.validation.ConstraintViolationException;

import org.springframework.web.HttpRequestMethodNotSupportedException;

@ControllerAdvice 
public class CustomGlobalExceptionHandler extends ResponseEntityExceptionHandler {
    
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
      CustomErrorDetails customErrorDetails = new CustomErrorDetails(LocalDateTime.now(), "From MethodArgumentNotFound in GlobalExceptionHandler", ex.getMessage());
      return new ResponseEntity<>(customErrorDetails,HttpStatus.BAD_REQUEST);
   }

   @Override 
   protected ResponseEntity<Object> handleHttpRequestMethodNotSupported( HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
      CustomErrorDetails customErrorDetails = new CustomErrorDetails(LocalDateTime.now(), "From HttpRequestMethodNotSupported in GlobalExceptionHandler", ex.getMessage());
      return new ResponseEntity<>(customErrorDetails,HttpStatus.METHOD_NOT_ALLOWED);
   }

    @ExceptionHandler(UserExistsException.class)
    public final ResponseEntity<Object> handleUserExistsException(UserExistsException ex, WebRequest request) {
        CustomErrorDetails customErrorDetails = new CustomErrorDetails(
            LocalDateTime.now(), 
            ex.getMessage(), 
            request.getDescription(false)
        );
        return new ResponseEntity<>(customErrorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public final ResponseEntity<Object> handleUserNotFoundException(UserNotFoundException ex, WebRequest request) {
        CustomErrorDetails customErrorDetails = new CustomErrorDetails(
            LocalDateTime.now(), 
            ex.getMessage(), 
            request.getDescription(false)
        );
        return new ResponseEntity<>(customErrorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler (UserNameNotFoundException.class)
    public final ResponseEntity<Object> handleUserNameNotFoundException(UserNameNotFoundException ex, WebRequest request) {
        CustomErrorDetails customErrorDetails = new CustomErrorDetails(
            LocalDateTime.now(), 
            ex.getMessage(), 
            request.getDescription(false)
        );
        return new ResponseEntity<>(customErrorDetails, HttpStatus.NOT_FOUND);
    }

    // ConstraintVoilationException
    @ExceptionHandler (ConstraintViolationException.class)
    public final ResponseEntity<Object> handleConstraintViolationException(ConstraintViolationException ex, WebRequest request){
      CustomErrorDetails customErrorDetails = new CustomErrorDetails(LocalDateTime.now(), ex.getMessage(), request.getDescription(false));
      return new ResponseEntity<>(customErrorDetails,HttpStatus.BAD_REQUEST);
    }
}
