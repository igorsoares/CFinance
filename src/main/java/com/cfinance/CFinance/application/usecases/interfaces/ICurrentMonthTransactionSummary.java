package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.views.NetMonthBalance;

public interface ICurrentMonthTransactionSummary {
    NetMonthBalance execute(User user);
}
