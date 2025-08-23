package com.cfinance.CFinance.core.exceptions.user;

public class UsernameAlreadyExists extends RuntimeException{
    public UsernameAlreadyExists() {
        super("Username already exists");
    }

    public UsernameAlreadyExists(String message) {
        super(message);
    }
}
