package com.cfinance.CFinance.core.exceptions.user;

public class BadCredentialsException extends RuntimeException{

    public BadCredentialsException() {
        super("Invalid user or password.");
    }

    public BadCredentialsException(String message) {
        super(message);
    }
}
