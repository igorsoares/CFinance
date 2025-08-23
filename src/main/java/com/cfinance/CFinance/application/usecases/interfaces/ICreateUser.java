package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.User;

public interface ICreateUser {
    User execute(User user);
}
