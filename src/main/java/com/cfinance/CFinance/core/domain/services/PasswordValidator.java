package com.cfinance.CFinance.core.domain.services;

import com.cfinance.CFinance.core.domain.interfaces.IPasswordValidation;
import com.cfinance.CFinance.core.exceptions.user.WeakPasswordException;

public class PasswordValidator implements IPasswordValidation {

    private final String R_AT_LEAST_ONE_NUMBER = ".*[0-9].*";
    private final String R_AT_LEAST_ONE_UPPERCASE_LETTER = ".*[A-Z].*";
    private final int L_MINIMUM_CHARACTER_SIZE = 8;

    /**
     * The password must contain :
     * <p> At least {@link #L_MINIMUM_CHARACTER_SIZE characters} long (by default 8)
     * <p> At least {@code one} number
     * <p> At least one uppercase letter
     *
     * @param password raw password
     * @return true if the password is valid according to the rules
     */
    @Override
    public Boolean validatePassword(String password) {
        if(password == null || password.isEmpty()){
            throw new WeakPasswordException("Empty password");
        }

        if (password.length() < L_MINIMUM_CHARACTER_SIZE) {
            throw new WeakPasswordException("Password must be at least 8 characters long");
        }

        if (!password.matches(R_AT_LEAST_ONE_NUMBER)) {
            throw new WeakPasswordException("Password must contain at least one number");
        }

        if (!password.matches(R_AT_LEAST_ONE_UPPERCASE_LETTER)) {
            throw new WeakPasswordException("Password must contain at least one uppercase letter");
        }

        return Boolean.TRUE;
    }

}
