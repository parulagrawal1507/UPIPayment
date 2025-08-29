package org.example.exception;

public class InsufficientBalanceException extends UPIException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
} 