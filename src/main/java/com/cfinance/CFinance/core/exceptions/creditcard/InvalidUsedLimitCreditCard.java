package com.cfinance.CFinance.core.exceptions.creditcard;

public class InvalidUsedLimitCreditCard extends RuntimeException{
    public InvalidUsedLimitCreditCard(){
        super("Invalid used limit. Less or equal zero.");
    }

    public InvalidUsedLimitCreditCard(String message) {
        super(message);
    }
}
