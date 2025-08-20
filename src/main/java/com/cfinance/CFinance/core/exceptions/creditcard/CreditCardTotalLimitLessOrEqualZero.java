package com.cfinance.CFinance.core.exceptions.creditcard;

public class CreditCardTotalLimitLessOrEqualZero extends RuntimeException{
    public CreditCardTotalLimitLessOrEqualZero(){
        super("Invalid total limit");
    }

    public CreditCardTotalLimitLessOrEqualZero(String message) {
        super(message);
    }
}
