package com.cfinance.CFinance.application.usecases.user;

import com.cfinance.CFinance.application.usecases.interfaces.IAuthService;
import com.cfinance.CFinance.application.usecases.interfaces.IAuthentication;
import com.cfinance.CFinance.core.views.UserAuthenticated;

public class AuthenticationUseCase implements IAuthentication {
    private final IAuthService authenticate; // Spring inject

    public AuthenticationUseCase(IAuthService authenticate) {
        this.authenticate = authenticate;
    }

    @Override
    public UserAuthenticated execute(String username, String password) {
        return authenticate.authenticate(username, password);
    }
}
