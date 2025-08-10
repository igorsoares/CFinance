package com.cfinance.CFinance.core.exceptions;

public class CategoryDoesNotExists extends RuntimeException{

    public CategoryDoesNotExists(){
        super("Category does not exists.");
    }

    public CategoryDoesNotExists(String message) {
        super(message);
    }
}
