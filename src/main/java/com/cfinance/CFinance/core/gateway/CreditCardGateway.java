package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.CreditCard;

public interface CreditCardGateway {
    void saveCreditCard(CreditCard creditCard);

    CreditCard findByIdAndUser(Long cardId, Long userId);
}
