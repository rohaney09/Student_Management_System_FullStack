package org.example.studentspringboot.exception;

import org.example.studentspringboot.dto.CommonResponce;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<CommonResponce>  handleDataNotFoundException(DataNotFoundException ex){
        return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CommonResponce(true, ex.getMessage(),null));
    }
}
