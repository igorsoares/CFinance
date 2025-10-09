package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Invoice;

import java.time.LocalDateTime;
import java.util.Optional;

public interface InvoiceGateway {
    Optional<Invoice> findInvoiceByUserIdAndCreditCardAndClosingDate(Long userId, Long creditCardId, LocalDateTime closingDate);
    void save(Invoice invoice);
}
