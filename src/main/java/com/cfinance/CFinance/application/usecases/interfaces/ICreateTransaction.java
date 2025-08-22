package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.Transaction;

public interface ICreateTransaction {
    void execute(Transaction transaction);
}
