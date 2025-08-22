package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.User;

import java.util.List;

public interface IGetCurrentMonthTransactions {
    List<Transaction> execute(User user);
}
