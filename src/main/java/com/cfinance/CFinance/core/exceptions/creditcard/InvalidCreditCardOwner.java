package com.cfinance.CFinance.core.exceptions.creditcard;

public class InvalidCreditCardOwner extends RuntimeException{

    public InvalidCreditCardOwner() {
        super("Invalid credit card owner");
    }

    public InvalidCreditCardOwner(String message) {
        super(message);
    }
}
