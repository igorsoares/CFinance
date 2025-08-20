package com.cfinance.CFinance.core.exceptions.creditcard;

public class InvalidCreditCardDescription extends RuntimeException{
    public InvalidCreditCardDescription(){
        super("Invalid credit card description");
    }

    public InvalidCreditCardDescription(String message) {
        super(message);
    }
}
