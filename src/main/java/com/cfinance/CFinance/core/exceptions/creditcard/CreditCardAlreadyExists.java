package com.cfinance.CFinance.core.exceptions.creditcard;

public class CreditCardAlreadyExists extends RuntimeException{

    public CreditCardAlreadyExists() {
        super("The given credit card already exists");
    }

    public CreditCardAlreadyExists(String message) {
        super(message);
    }
}
