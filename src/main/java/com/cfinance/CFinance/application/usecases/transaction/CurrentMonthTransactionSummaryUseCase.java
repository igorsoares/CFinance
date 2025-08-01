package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;

public class CurrentMonthTransactionSummaryUseCase {
    private final TransactionGateway transactionGateway;

    public CurrentMonthTransactionSummaryUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    public NetMonthBalance execute(Long idUser) {
        return transactionGateway.currentMonthNetBalance(idUser).orElse(null);
    }
}
