package com.example.payFlow.exception;

public class NonZeroBalanceException extends RuntimeException {
    public NonZeroBalanceException(String message) {
        super(message);
    }
}
