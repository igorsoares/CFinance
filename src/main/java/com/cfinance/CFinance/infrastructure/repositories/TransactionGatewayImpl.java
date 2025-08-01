package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.repositories.jpa.TransactionRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TransactionGatewayImpl implements TransactionGateway {

    private final TransactionRepositoryJpa transactionRepositoryJpa;

    public TransactionGatewayImpl(TransactionRepositoryJpa transactionRepositoryJpa) {
        this.transactionRepositoryJpa = transactionRepositoryJpa;
    }

    @Override
    public Transaction save(Transaction transaction) {
        return null;
    }

    @Override
    public List<Transaction> listAllByUser(Long idUser) {
        return List.of();
    }

    @Override
    public Optional<NetMonthBalance> currentMonthNetBalance(Long idUser) {
        return transactionRepositoryJpa.getCurrentMonthNetBalance();
    }

    @Override
    public NetMonthBalance customNetBalanceByMonthAndYear(Long idUser, Long month, Long year) {
        return transactionRepositoryJpa.getCustomMonthNetBalance(month, year);
    }

}
