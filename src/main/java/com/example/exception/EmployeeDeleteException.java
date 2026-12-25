package com.example.exception;

public class EmployeeDeleteException extends RuntimeException{
    public EmployeeDeleteException(String message,Throwable cause) {
        super(message,cause);
    }
}
