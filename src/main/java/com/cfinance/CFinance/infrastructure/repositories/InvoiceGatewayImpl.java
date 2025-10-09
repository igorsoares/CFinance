package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.gateway.InvoiceGateway;
import com.cfinance.CFinance.infrastructure.mappers.InvoiceMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.InvoiceRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public class InvoiceGatewayImpl implements InvoiceGateway {
    private final InvoiceRepositoryJpa invoiceRepositoryJpa;
    private final InvoiceMapperInfra invoiceMapperInfra;

    public InvoiceGatewayImpl(InvoiceRepositoryJpa invoiceRepositoryJpa, InvoiceMapperInfra invoiceMapperInfra) {
        this.invoiceRepositoryJpa = invoiceRepositoryJpa;
        this.invoiceMapperInfra = invoiceMapperInfra;
    }

    @Override
    public Optional<Invoice> findInvoiceByUserIdAndCreditCardAndClosingDate(Long userId, Long creditCardId, LocalDateTime closingDate) {
        return Optional.empty();
    }

    @Override
    public void save(Invoice invoice) {
        InvoiceEntity invoiceCoreToEntity = invoiceMapperInfra.domainToEntity(invoice);
        invoiceRepositoryJpa.save(invoiceCoreToEntity);
    }
}
