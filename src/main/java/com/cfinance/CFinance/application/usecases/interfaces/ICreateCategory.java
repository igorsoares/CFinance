package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;

public interface ICreateCategory {
    void execute(User user, Category category);
}
