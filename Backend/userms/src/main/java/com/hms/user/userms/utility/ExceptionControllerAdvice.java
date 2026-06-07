package com.hms.user.userms.utility;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hms.user.userms.exception.HmsException;

import org.springframework.web.bind.MethodArgumentNotValidException;

import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;


@RestControllerAdvice
public class ExceptionControllerAdvice {

    @Autowired
    Environment environment;

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> exceptionHandler(Exception e) {
        e.printStackTrace();
        ErrorInfo error = new ErrorInfo(
                e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(HmsException.class)
    public ResponseEntity<ErrorInfo> HmsExceptionHandler(HmsException e) {

        ErrorInfo error = new ErrorInfo(
                environment.getProperty(e.getMessage()), //e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDateTime.now()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler({
        org.springframework.web.reactive.function.client.WebClientResponseException.class
    })
    public ResponseEntity<ErrorInfo> handleWebClientException(org.springframework.web.reactive.function.client.WebClientResponseException e) {
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
            ErrorInfo errorInfo = mapper.readValue(e.getResponseBodyAsString(), ErrorInfo.class);
            return new ResponseEntity<>(errorInfo, HttpStatus.valueOf(e.getStatusCode().value()));
        } catch (Exception ex) {
            ErrorInfo error = new ErrorInfo(
                e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDateTime.now()
            );
            return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        ConstraintViolationException.class
    })
    public ResponseEntity<ErrorInfo> handleValidation(Exception e) {
    
        String errorMsg;
    
        if (e instanceof MethodArgumentNotValidException manv) {
            errorMsg = manv.getBindingResult()
                           .getAllErrors()
                           .stream()
                           .map(ObjectError::getDefaultMessage)
                           .collect(Collectors.joining(", "));
        } else {
            ConstraintViolationException cve = (ConstraintViolationException) e;
            errorMsg = cve.getConstraintViolations()
                          .stream()
                          .map(v -> v.getMessage())
                          .collect(Collectors.joining(", "));
        }
    
        ErrorInfo error = new ErrorInfo(
                errorMsg,
                HttpStatus.BAD_REQUEST.value(),
                LocalDateTime.now()
        );
    
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    
}