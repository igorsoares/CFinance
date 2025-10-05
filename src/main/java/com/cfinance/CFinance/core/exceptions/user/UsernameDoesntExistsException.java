package com.cfinance.CFinance.core.exceptions.user;

public class UsernameDoesntExistsException extends RuntimeException{

    public UsernameDoesntExistsException() {
        super("The given username does not exists");
    }

    public UsernameDoesntExistsException(String message) {
        super(message);
    }
}
