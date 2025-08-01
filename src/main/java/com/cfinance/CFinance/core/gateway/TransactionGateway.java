package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.views.NetMonthBalance;

import java.util.List;
import java.util.Optional;

public interface TransactionGateway {
    Transaction save(Transaction transaction);

    List<Transaction> listAllByUser(Long idUser);

    Optional<NetMonthBalance> currentMonthNetBalance(Long idUser);

    NetMonthBalance customNetBalanceByMonthAndYear(Long idUser, Long month, Long year);
}
