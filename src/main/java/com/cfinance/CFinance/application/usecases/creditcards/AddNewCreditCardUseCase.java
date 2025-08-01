package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.core.gateway.TransactionGateway;

public class AddNewCreditCardUseCase {
    private final TransactionGateway transactionGateway;

    public AddNewCreditCardUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    void execute(){

    }
}
