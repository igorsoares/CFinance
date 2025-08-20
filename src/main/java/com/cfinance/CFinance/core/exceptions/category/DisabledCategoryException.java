package com.cfinance.CFinance.core.exceptions.category;

public class DisabledCategoryException extends RuntimeException{
    public DisabledCategoryException() {
        super("Category is disabled");
    }

    public DisabledCategoryException(String message) {
        super(message);
    }
}
