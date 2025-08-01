package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;

import java.util.Optional;

public class NetBalanceByMonthAndYearUseCase {

    private final TransactionGateway transactionGateway;

    public NetBalanceByMonthAndYearUseCase(TransactionGateway transactionGateway) {
        this.transactionGateway = transactionGateway;
    }

    public NetMonthBalance execute(Long idUser, Long month, Long year) {
        return transactionGateway.customNetBalanceByMonthAndYear(idUser, month, year);
    }

}
