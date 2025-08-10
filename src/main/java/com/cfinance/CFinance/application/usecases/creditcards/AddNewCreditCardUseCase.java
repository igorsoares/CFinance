package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;

public class AddNewCreditCardUseCase {
    private final CreditCardGateway creditCardGateway;

    public AddNewCreditCardUseCase(CreditCardGateway creditCardGateway) {
        this.creditCardGateway = creditCardGateway;
    }

    void execute(CreditCard creditCard) {

        creditCardGateway.saveCreditCard(1L, creditCard);
    }
}
