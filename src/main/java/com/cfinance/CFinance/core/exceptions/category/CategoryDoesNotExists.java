package com.cfinance.CFinance.core.exceptions.category;

public class CategoryDoesNotExists extends RuntimeException{

    public CategoryDoesNotExists(){
        super("Category does not exists.");
    }

    public CategoryDoesNotExists(String message) {
        super(message);
    }
}
