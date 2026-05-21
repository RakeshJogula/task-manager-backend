package com.task_manager.task_manager_backend.dto;

import java.time.LocalDateTime;

public class ErrorResponseDTO {
    private String message;
    private int status;

    private LocalDateTime localDateTime;

    private String path;

    private String errorCode;
    private String details;



    public ErrorResponseDTO(String message, int status, LocalDateTime localDateTime,String path) {
        this.message = message;
        this.status = status;
        this.localDateTime = localDateTime;
        this.path = path;
    }


    public ErrorResponseDTO(String validationFailed, int status, LocalDateTime now, String requestURI, String validationError, String join) {
        this.message = validationFailed;
        this.status = status;
        this.localDateTime = now;
        this.path = requestURI;
        this.errorCode = validationError;
        this.details = join;

    }
}
