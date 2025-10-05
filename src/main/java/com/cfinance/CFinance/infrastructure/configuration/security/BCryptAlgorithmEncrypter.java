package com.cfinance.CFinance.infrastructure.configuration.security;

import com.cfinance.CFinance.application.usecases.interfaces.IPasswordEncrypter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptAlgorithmEncrypter implements IPasswordEncrypter {
    @Override
    public String encrypt(String rawPassword) {
        return new BCryptPasswordEncoder().encode(rawPassword);
    }
}
