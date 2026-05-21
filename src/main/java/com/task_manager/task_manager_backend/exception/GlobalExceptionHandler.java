package com.task_manager.task_manager_backend.exception;

import com.task_manager.task_manager_backend.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.List;

/*
RestControllerAdvice

Combines:
@ControllerAdvice
@ResponseBody
👉 Means:
Handles exceptions globally
Returns JSON response directly?*/

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResouceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleResourceNotFound(ResouceNotFoundException exception, HttpServletRequest request){
        logger.warn(" Resource not found found URI: {}, message : {}" ,request.getRequestURI(),exception.getMessage());
        ErrorResponseDTO error = new ErrorResponseDTO(
                exception.getMessage(),
                404,
                LocalDateTime.now(),
                request.getRequestURI());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidation(MethodArgumentNotValidException ex , HttpServletRequest request){

          logger.warn(" Error due to Method Argument In valid for request :{} , message :{}",request.getRequestURI(),ex.getMessage());
           List<String> errors = ex.getBindingResult().getFieldErrors()
                   .stream()
                   .map(error->error.getField()+":"+error.getDefaultMessage())
                   .toList();
        ErrorResponseDTO error = new ErrorResponseDTO(
                "Validation failed",
                400,
                LocalDateTime.now(),
                request.getRequestURI(),
                "VALIDATION_ERROR",
                String.join(", ", errors)
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> genericException(Exception ex,HttpServletRequest request){
        logger.error("Unexpected error at URI: {}", request.getRequestURI(), ex);
        ErrorResponseDTO error = new ErrorResponseDTO(
                "Validation failed",
                404,
                LocalDateTime.now(),
                request.getRequestURI()
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }





}
