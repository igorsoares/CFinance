package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.INetBalanceByMonthAndYear;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;

public class NetBalanceByMonthAndYearUseCase implements INetBalanceByMonthAndYear {

    private final TransactionGateway transactionGateway;

    public NetBalanceByMonthAndYearUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    @Override
    public NetMonthBalance execute(User user, Long month, Long year) {
        return transactionGateway.customNetBalanceByMonthAndYear(user.getId(), month, year);
    }

}
