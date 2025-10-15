package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface InvoiceRepositoryJpa extends JpaRepository<InvoiceEntity, Long> {

    @Query(value = """
                select sum(t.value_transaction ) from invoice i
                join transactions t on t.invoice_id = i.id
                where t.user_id = :userId and i.id = :id
            """, nativeQuery = true)
    BigDecimal getSumOfInvoiceById(Long id, Long userId);

    @Query("select inv from InvoiceEntity inv where inv.user.id = :userId and inv.creditCard.id = :creditCardId and inv.closingDay = :closingDate")
    Optional<InvoiceEntity> findInvoiceByUserIdAndCreditCardIdAndClosingDate(Long userId, Long creditCardId, LocalDateTime closingDate);
}
