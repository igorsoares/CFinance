package com.cfinance.CFinance.core.exceptions.invoice;

public class InvoiceDoesNotExists extends RuntimeException{
    public InvoiceDoesNotExists() {
        super("The given invoice doesn't exists");
    }

    public InvoiceDoesNotExists(String message) {
        super(message);
    }
}
