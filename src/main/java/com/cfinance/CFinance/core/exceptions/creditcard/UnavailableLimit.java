package com.cfinance.CFinance.core.exceptions.creditcard;

public class UnavailableLimit extends RuntimeException{

    public UnavailableLimit() {
        super("Unavailable limit");
    }

    public UnavailableLimit(String message) {
        super(message);
    }
}
