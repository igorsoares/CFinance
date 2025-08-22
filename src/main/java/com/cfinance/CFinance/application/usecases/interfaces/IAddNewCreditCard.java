package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.CreditCard;

public interface IAddNewCreditCard {
    void execute(CreditCard creditCard);
}
