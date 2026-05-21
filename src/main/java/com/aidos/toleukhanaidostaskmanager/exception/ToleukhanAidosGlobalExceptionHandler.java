package com.aidos.toleukhanaidostaskmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestControllerAdvice
public class ToleukhanAidosGlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleException(Exception e) {

        return Map.of(
                "error",
                e.getMessage()
        );
    }
}