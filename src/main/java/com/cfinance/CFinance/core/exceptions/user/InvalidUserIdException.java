package com.cfinance.CFinance.core.exceptions.user;

public class InvalidUserIdException extends RuntimeException{
    public InvalidUserIdException() {
        super("Invalid user id");
    }

    public InvalidUserIdException(String message) {
        super(message);
    }
}
