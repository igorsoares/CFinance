package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.TransactionGateway;

import java.util.List;

public class GetCurrentMonthTransactionsUseCase {
    private TransactionGateway transactionGateway;

    public GetCurrentMonthTransactionsUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    public List<Transaction> execute(User user){
        return transactionGateway.findAllTransactionsCurrentMonth(null);
    }
}
