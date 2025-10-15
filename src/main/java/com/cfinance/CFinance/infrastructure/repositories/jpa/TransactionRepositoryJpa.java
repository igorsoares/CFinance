package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.persistence.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepositoryJpa extends JpaRepository<TransactionEntity, Long> {

    @Query("""
                    SELECT new com.cfinance.CFinance.core.views.NetMonthBalance(
                      SUM(tr.valueTransaction) filter ( where tr.type='INCOME' ),
                      SUM(tr.valueTransaction) filter ( where tr.type='EXPENSE' ),
                      SUM(tr.valueTransaction) filter ( where tr.type='INCOME' ) - SUM(tr.valueTransaction) filter ( where tr.type='EXPENSE' )
                    )
                    FROM TransactionEntity tr
                    WHERE
                      EXTRACT(MONTH FROM tr.transactionDate) = EXTRACT(MONTH FROM CURRENT_TIMESTAMP)
                      AND EXTRACT(YEAR FROM tr.transactionDate) = EXTRACT(YEAR FROM CURRENT_TIMESTAMP)
                      AND tr.user.id = :idUser
            """)
    Optional<NetMonthBalance> getCurrentMonthNetBalance(Long idUser);

    @Query("""
                    SELECT new com.cfinance.CFinance.core.views.NetMonthBalance(
                      SUM(tr.valueTransaction) filter ( where tr.type='INCOME' ),
                      SUM(tr.valueTransaction) filter ( where tr.type='EXPENSE' ),
                      SUM(tr.valueTransaction) filter ( where tr.type='INCOME' ) - SUM(tr.valueTransaction) filter ( where tr.type='EXPENSE' )
                    )
                    FROM TransactionEntity tr
                    WHERE
                      EXTRACT(MONTH FROM tr.transactionDate) = :month
                      AND EXTRACT(YEAR FROM tr.transactionDate) = :year
                      AND tr.user.id = :idUser
            """)
    NetMonthBalance getCustomMonthNetBalance(Long month, Long year, Long idUser);

    @Query("""
            SELECT tr FROM TransactionEntity tr
            WHERE
                EXTRACT(MONTH FROM tr.transactionDate) = EXTRACT(MONTH FROM CURRENT_TIMESTAMP)
                AND EXTRACT(YEAR FROM tr.transactionDate) = EXTRACT(YEAR FROM CURRENT_TIMESTAMP)
                AND tr.user.id = :idUser
            """)
    List<TransactionEntity> findCurrentMonthTransactionsByUser(Long idUser);
}
