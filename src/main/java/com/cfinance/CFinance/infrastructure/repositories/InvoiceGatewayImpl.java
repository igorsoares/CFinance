package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.gateway.InvoiceGateway;
import com.cfinance.CFinance.infrastructure.mappers.InvoiceMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.InvoiceRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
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
    public BigDecimal getSumInvoiceById(Long id, Long userId) {
        return invoiceRepositoryJpa.getSumOfInvoiceById(id, userId);
    }

    @Override
    public Optional<Invoice> findById(Long id) {
        return invoiceRepositoryJpa.findById(id).map(invoiceMapperInfra::entityToDomain);
    }

    @Override
    public Optional<Invoice> findInvoiceByUserIdAndCreditCardAndClosingDate(Long userId, Long creditCardId, LocalDateTime closingDate) {
        return invoiceRepositoryJpa.findInvoiceByUserIdAndCreditCardIdAndClosingDate(userId, creditCardId, closingDate).map(invoiceMapperInfra::entityToDomain);
    }

    @Override
    public Invoice save(Invoice invoice) {
        InvoiceEntity invoiceCoreToEntity = invoiceMapperInfra.toEntity(invoice);
        InvoiceEntity savedInvoice = invoiceRepositoryJpa.save(invoiceCoreToEntity);
        return invoiceMapperInfra.entityToDomain(savedInvoice);
    }
}
