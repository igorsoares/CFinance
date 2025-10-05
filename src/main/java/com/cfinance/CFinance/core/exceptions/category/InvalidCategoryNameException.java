package com.cfinance.CFinance.core.exceptions.category;

public class InvalidCategoryNameException extends RuntimeException{

    public InvalidCategoryNameException() {
        super("Invalid category name");
    }

    public InvalidCategoryNameException(String message) {
        super(message);
    }
}
