package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.domain.User;

public interface IPayInvoiceUseCase {
    void execute(Invoice invoice, User user);
}
