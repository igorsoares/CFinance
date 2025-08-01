package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.gateway.TransactionGateway;

public class CreateTransactionUseCase {

    private final TransactionGateway transactionGateway;

    public CreateTransactionUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    public Transaction execute(Transaction transaction) {
        Transaction savedTransaction = transactionGateway.save(transaction);
        return savedTransaction;
    }

}
