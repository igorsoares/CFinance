package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.mappers.TransactionMapperInfra;
import com.cfinance.CFinance.infrastructure.repositories.jpa.TransactionRepositoryJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TransactionGatewayImpl implements TransactionGateway {

    @Autowired
    private TransactionRepositoryJpa transactionRepositoryJpa;

    @Autowired
    private TransactionMapperInfra transactionMapperInfra;

    @Override
    public void save(Transaction transaction) {
        transactionRepositoryJpa.save(transactionMapperInfra.domainToEntity(transaction));
    }

    @Override
    public List<Transaction> findAllTransactionsCurrentMonth(Long idUser) {
        return transactionRepositoryJpa.findCurrentMonthTransactionsByUser()
                .stream()
                .map(transactionMapperInfra::entityToDomain)
                .toList();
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
