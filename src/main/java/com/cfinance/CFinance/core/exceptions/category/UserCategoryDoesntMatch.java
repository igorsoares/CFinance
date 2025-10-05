package com.cfinance.CFinance.core.exceptions.category;

public class UserCategoryDoesntMatch extends RuntimeException{

    public UserCategoryDoesntMatch(){
        super("Category user doesn't match with the logged user");
    }

    public UserCategoryDoesntMatch(String message) {
        super(message);
    }
}
