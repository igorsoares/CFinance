package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.User;

public interface CreditCardGateway {
    void saveCreditCard(CreditCard creditCard);
}
