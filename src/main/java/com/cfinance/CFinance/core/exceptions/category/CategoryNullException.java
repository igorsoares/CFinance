package com.cfinance.CFinance.core.exceptions.category;

public class CategoryNullException extends RuntimeException{

    public CategoryNullException() {
        super("Category is null");
    }

    public CategoryNullException(String message) {
        super(message);
    }
}
