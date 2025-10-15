package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.creditcards.invoice.PayInvoiceUseCase;
import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.infrastructure.utils.GetUserFromSecurityContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/invoice")
public class InvoicePresentation {

    private final PayInvoiceUseCase payInvoiceUseCase;

    public InvoicePresentation(PayInvoiceUseCase payInvoiceUseCase) {
        this.payInvoiceUseCase = payInvoiceUseCase;
    }

    @PutMapping("/pay/{id}")
    public ResponseEntity<Void> payInvoiceById(@PathVariable("id") Long invoiceId) {
        Invoice invoice = new Invoice();
        invoice.setId(invoiceId);
        payInvoiceUseCase.execute(invoice, GetUserFromSecurityContextHolder.toUserDomain());
        return ResponseEntity.ok().build();
    }

}
