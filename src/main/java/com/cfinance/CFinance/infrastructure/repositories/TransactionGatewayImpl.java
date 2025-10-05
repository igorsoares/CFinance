package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.mappers.TransactionMapperInfra;
import com.cfinance.CFinance.infrastructure.repositories.jpa.TransactionRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TransactionGatewayImpl implements TransactionGateway {
    private final TransactionRepositoryJpa transactionRepositoryJpa;
    private final TransactionMapperInfra transactionMapperInfra;

    public TransactionGatewayImpl(TransactionRepositoryJpa transactionRepositoryJpa, TransactionMapperInfra transactionMapperInfra) {
        this.transactionRepositoryJpa = transactionRepositoryJpa;
        this.transactionMapperInfra = transactionMapperInfra;
    }

    @Override
    public void save(Transaction transaction) {
        transactionRepositoryJpa.save(transactionMapperInfra.domainToEntity(transaction));
    }

    @Override
    public void saveAll(List<Transaction> transactions) {
        transactionRepositoryJpa.saveAll(
                transactions.stream().map(transactionMapperInfra::domainToEntity).toList()
        );
    }

    @Override
    public List<Transaction> findAllTransactionsCurrentMonth(Long idUser) {
        return transactionRepositoryJpa.findCurrentMonthTransactionsByUser(idUser)
                .stream()
                .map(transactionMapperInfra::entityToDomain)
                .toList();
    }

    @Override
    public Optional<NetMonthBalance> currentMonthNetBalance(Long idUser) {
        return transactionRepositoryJpa.getCurrentMonthNetBalance(idUser);
    }

    @Override
    public NetMonthBalance customNetBalanceByMonthAndYear(Long idUser, Long month, Long year) {
        return transactionRepositoryJpa.getCustomMonthNetBalance(month, year, idUser);
    }

}
