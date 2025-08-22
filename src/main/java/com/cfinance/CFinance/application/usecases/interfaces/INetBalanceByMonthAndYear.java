package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.views.NetMonthBalance;

public interface INetBalanceByMonthAndYear {
    NetMonthBalance execute(User user, Long month, Long year);
}
