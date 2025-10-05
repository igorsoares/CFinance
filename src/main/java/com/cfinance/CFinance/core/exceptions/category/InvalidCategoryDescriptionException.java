package com.cfinance.CFinance.core.exceptions.category;

public class InvalidCategoryDescriptionException extends RuntimeException{

    public InvalidCategoryDescriptionException() {
        super("Invalid category description");
    }

    public InvalidCategoryDescriptionException(String message) {
        super(message);
    }
}
