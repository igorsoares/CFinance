package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Invoice;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

public interface InvoiceGateway {
    BigDecimal getSumInvoiceById(Long id, Long userId);
    Optional<Invoice> findById(Long id);
    Optional<Invoice> findInvoiceByUserIdAndCreditCardAndClosingDate(Long userId, Long creditCardId, LocalDateTime closingDate);
    Invoice save(Invoice invoice);
}
