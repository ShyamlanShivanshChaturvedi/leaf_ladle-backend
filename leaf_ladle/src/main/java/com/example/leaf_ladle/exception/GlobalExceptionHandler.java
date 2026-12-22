package com.example.leaf_ladle.exception;

import com.example.leaf_ladle.dto.exception.DataIntegrityViolationExceptionDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<DataIntegrityViolationExceptionDto> handleDataIntegrityException(
            DataIntegrityViolationException exception,
            HttpServletRequest request
    ){
        DataIntegrityViolationExceptionDto exceptionResponse =
                new DataIntegrityViolationExceptionDto(
                        Instant.now(),
                        HttpStatus.CONFLICT,
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        request.getRequestURI(),
                        "Data already exists in the database"
                );
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponse);
    }
}
