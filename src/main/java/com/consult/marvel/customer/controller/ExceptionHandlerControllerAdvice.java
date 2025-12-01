package com.consult.marvel.customer.controller;

import com.consult.marvel.customer.dto.status.Status;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Log4j2
public class ExceptionHandlerControllerAdvice {

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    public Status illegalArgumentExceptionHandler(IllegalArgumentException exception) {

        log.error("illegalArgumentExceptionHandler::IllegalArgumentException {}", exception.getMessage(), exception);
        Status status = new Status();
        status.setServerStatusCode(String.valueOf(HttpStatus.BAD_REQUEST.value()));
        status.setSeverity(Status.Severity.ERROR);
        status.setStatusDesc(exception.getMessage());
        return status;
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public Status exceptionHandler(Exception exception) {

        log.error("exceptionHandler::Exception {}", exception.getMessage(), exception);
        Status status = new Status();
        status.setServerStatusCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
        status.setSeverity(Status.Severity.ERROR);
        status.setStatusDesc(exception.getMessage());
        return status;

    }

}
