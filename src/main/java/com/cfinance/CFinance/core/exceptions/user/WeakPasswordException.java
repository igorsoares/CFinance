package com.cfinance.CFinance.core.exceptions.user;

public class WeakPasswordException extends RuntimeException {

    public WeakPasswordException() {
        super("Weak password");
    }

    public WeakPasswordException(String message) {
        super(message);
    }
}
