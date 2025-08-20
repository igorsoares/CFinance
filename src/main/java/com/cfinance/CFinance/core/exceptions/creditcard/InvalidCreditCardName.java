package com.cfinance.CFinance.core.exceptions.creditcard;

public class InvalidCreditCardName extends RuntimeException{
    public InvalidCreditCardName(){
        super("Invalid credit card name");
    }

    public InvalidCreditCardName(String message) {
        super(message);
    }
}
