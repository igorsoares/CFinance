package com.cfinance.CFinance.infrastructure.configuration.auth;

import com.cfinance.CFinance.application.usecases.interfaces.IAuthService;
import com.cfinance.CFinance.core.views.UserAuthenticated;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class AuthenticationService implements IAuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthenticationService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    @Override
    public UserAuthenticated authenticate(String username, String password) {
        try {
            Authentication authenticate = this.authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            if (authenticate.isAuthenticated()) {
                return new UserAuthenticated(jwtService.generateToken(username), username);
            }
        } catch (BadCredentialsException badCredentialsException) {
            throw new com.cfinance.CFinance.core.exceptions.user.BadCredentialsException();
        }

        return null;
    }
}
