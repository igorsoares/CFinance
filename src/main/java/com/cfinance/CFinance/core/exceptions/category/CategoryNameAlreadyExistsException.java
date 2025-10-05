package com.cfinance.CFinance.core.exceptions.category;

public class CategoryNameAlreadyExistsException extends RuntimeException{

    public CategoryNameAlreadyExistsException() {
        super("The given category's name already exists for the current user");
    }

    public CategoryNameAlreadyExistsException(String message) {
        super(message);
    }
}
