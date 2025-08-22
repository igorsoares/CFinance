package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.views.UserAuthenticated;

public interface IAuthentication {
    UserAuthenticated execute(String username, String password);
}
