package com.task_manager.task_manager_backend.exception;
/*
❌ Do NOT add logger inside exception class
✔ Reason:

Exception should be lightweight
Logging here causes duplicate logs
*/
public class ResouceNotFoundException extends RuntimeException{
    public ResouceNotFoundException(String message){
        super(message);
    }
}
