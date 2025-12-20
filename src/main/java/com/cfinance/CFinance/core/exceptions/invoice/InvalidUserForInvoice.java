package com.cfinance.CFinance.core.exceptions.invoice;

public class InvalidUserForInvoice extends RuntimeException{
    public InvalidUserForInvoice() {
        super("The given user does not correspond to the logged user");
    }

    public InvalidUserForInvoice(String message) {
        super(message);
    }
}
