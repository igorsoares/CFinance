package com.cfinance.CFinance.core.exceptions.creditcard;

public class NullableCreditCard extends RuntimeException{
    public NullableCreditCard() {
        super("The requested credit card is null");
    }

    public NullableCreditCard(String message) {
        super(message);
    }
}
