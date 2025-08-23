package com.cfinance.CFinance.core.exceptions.user;

public class InvalidUserRoleCreation extends RuntimeException{

    public InvalidUserRoleCreation() {
        super("Error on create user. Role unauthorized");
    }

    public InvalidUserRoleCreation(String message) {
        super(message);
    }
}
