package com.cfinance.CFinance.core.exceptions;

public class InvalidPaymentMethod extends RuntimeException{

    public InvalidPaymentMethod() {
        super("Invalid payment method.");
    }

    public InvalidPaymentMethod(String message) {
        super(message);
    }
}
