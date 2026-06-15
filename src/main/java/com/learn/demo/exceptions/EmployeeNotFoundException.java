package com.learn.demo.exceptions;

public class EmployeeNotFoundException extends RuntimeException {
    public String getMessage() { return super.getMessage(); }
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}