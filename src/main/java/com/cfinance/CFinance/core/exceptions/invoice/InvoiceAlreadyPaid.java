package com.cfinance.CFinance.core.exceptions.invoice;

public class InvoiceAlreadyPaid extends RuntimeException{
    public InvoiceAlreadyPaid() {
        super("The given invoice is already paid");
    }

    public InvoiceAlreadyPaid(String message) {
        super(message);
    }
}
