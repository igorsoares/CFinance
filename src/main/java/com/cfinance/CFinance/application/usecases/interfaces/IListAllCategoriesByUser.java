package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;

import java.util.List;

public interface IListAllCategoriesByUser {
    List<Category> execute(User user);
}
