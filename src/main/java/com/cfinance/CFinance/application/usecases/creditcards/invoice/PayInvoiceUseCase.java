package com.cfinance.CFinance.application.usecases.creditcards.invoice;

import com.cfinance.CFinance.application.usecases.interfaces.IPayInvoiceUseCase;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.exceptions.invoice.InvalidUserForInvoice;
import com.cfinance.CFinance.core.exceptions.invoice.InvoiceAlreadyPaid;
import com.cfinance.CFinance.core.exceptions.invoice.InvoiceDoesNotExists;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;
import com.cfinance.CFinance.core.gateway.InvoiceGateway;

import java.math.BigDecimal;

public class PayInvoiceUseCase implements IPayInvoiceUseCase {
    private final InvoiceGateway invoiceGateway;
    private final CreditCardGateway creditCardGateway;

    public PayInvoiceUseCase(InvoiceGateway invoiceGateway, CreditCardGateway creditCardGateway) {
        this.invoiceGateway = invoiceGateway;
        this.creditCardGateway = creditCardGateway;
    }

    /**
     * This method must verify if the given invoice exists. If so, it must set {@code paid} as {@code true} and
     * sum back on the credit card
     *
     * @param invoice the given invoice
     */
    @Override
    public void execute(Invoice invoice, User user) {
        Invoice givenInvoice = invoiceGateway.findById(invoice.getId()).orElseThrow(InvoiceDoesNotExists::new);

        if (givenInvoice.getPaid()) {
            throw new InvoiceAlreadyPaid();
        }

        if (!givenInvoice.getUser().getId().equals(user.getId())) {
            throw new InvalidUserForInvoice();
        }

        givenInvoice.setPaid(Boolean.TRUE);

        BigDecimal invoiceSum = invoiceGateway.getSumInvoiceById(invoice.getId(), user.getId());

        CreditCard creditCardFromInvoice = givenInvoice.getCreditCard();

        creditCardFromInvoice.setAvailableLimit(creditCardFromInvoice.getAvailableLimit().add(invoiceSum));

        creditCardGateway.saveCreditCard(creditCardFromInvoice);
        invoiceGateway.save(givenInvoice);
    }
}
