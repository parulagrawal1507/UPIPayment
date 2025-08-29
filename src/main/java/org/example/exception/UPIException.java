package org.example.exception;

public class UPIException extends RuntimeException {
    public UPIException(String message) {
        super(message);
    }
    
    public UPIException(String message, Throwable cause) {
        super(message, cause);
    }
} 