package com.urlshortner.urlshortner.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Map<String, Object>> handleCustomException(CustomException ex){

        logger.info("Custom exception thrown : {}", ex.getMessage());

        Map<String, Object> body = new HashMap<>();
        body.put("code", ex.getErrorCode().name());
        body.put("message", ex.getMessage());
        body.put("timestamp", LocalDateTime.now());

        HttpStatus status = HttpStatus.BAD_REQUEST;

        if(ex.getErrorCode() == ErrorCode.URL_NOT_FOUND){
            status = HttpStatus.NOT_FOUND;
        }

        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(Exception ex){

        logger.error("Unhandled Exception: ", ex);

        Map<String, Object> body = new HashMap<>();
        body.put("code", ErrorCode.INTERNAL_ERROR.name());
        body.put("message", "Something went wrong. Please try again.");
        body.put("timestamp", LocalDateTime.now());

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
