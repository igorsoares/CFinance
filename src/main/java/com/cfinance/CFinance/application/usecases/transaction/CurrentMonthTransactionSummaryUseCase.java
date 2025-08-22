package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.ICurrentMonthTransactionSummary;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;

public class CurrentMonthTransactionSummaryUseCase implements ICurrentMonthTransactionSummary {
    private final TransactionGateway transactionGateway;

    public CurrentMonthTransactionSummaryUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    @Override
    public NetMonthBalance execute(User user) {
        return transactionGateway.currentMonthNetBalance(user.getId()).orElse(null);
    }
}
