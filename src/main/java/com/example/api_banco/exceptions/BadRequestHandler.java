package com.example.api_banco.exceptions;

import org.apache.coyote.BadRequestException;
import org.postgresql.util.PSQLException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@RestControllerAdvice
public class BadRequestHandler {

    @ExceptionHandler(value = {MethodArgumentNotValidException.class})
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public BaseExceptionResponse handle(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors().stream().map(er -> er.getField() + ":" + er.getDefaultMessage()).toList();
        return new BaseExceptionResponse(HttpStatus.BAD_REQUEST.value(), Date.from(Instant.now()), errors);
    }

    @ExceptionHandler(value = {BadRequestException.class})
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public BaseExceptionResponse handle(BadRequestException ex) {
        return new BaseExceptionResponse(HttpStatus.BAD_REQUEST.value(), Date.from(Instant.now()), List.of(ex.getMessage()));
    }

    @ExceptionHandler(value = {PSQLException.class})
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public BaseExceptionResponse handle(PSQLException ex) {

        return new BaseExceptionResponse(HttpStatus.BAD_REQUEST.value(), Date.from(Instant.now()), List.of(ex.getMessage()));
    }

    @ExceptionHandler(value = {DataIntegrityViolationException.class})
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public BaseExceptionResponse handle(DataIntegrityViolationException ex) {
        return new BaseExceptionResponse(HttpStatus.BAD_REQUEST.value(), Date.from(Instant.now()), List.of(ex.getMessage()));
    }
}

