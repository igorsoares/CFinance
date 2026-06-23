package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.IGetCurrentMonthTransactions;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.TransactionGateway;

import java.util.List;

public class GetCurrentMonthTransactionsUseCase implements IGetCurrentMonthTransactions {
    private final TransactionGateway transactionGateway;

    public GetCurrentMonthTransactionsUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    @Override
    public List<Transaction> execute(User user) {
        return transactionGateway.findAllTransactionsCurrentMonth(user.getId());
    }
}
