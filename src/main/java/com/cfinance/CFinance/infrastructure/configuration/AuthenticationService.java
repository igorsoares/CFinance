package com.cfinance.CFinance.infrastructure.configuration;

import com.cfinance.CFinance.application.usecases.interfaces.IAuthService;
import com.cfinance.CFinance.core.views.UserAuthenticated;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

@Component
public class AuthenticationService implements IAuthService {
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }


    @Override
    public UserAuthenticated authenticate(String username, String password) {
        var x = this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        return null;
    }
}
