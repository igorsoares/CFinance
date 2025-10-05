package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.CreditCard;

import java.util.List;

public interface CreditCardGateway {
    void saveCreditCard(CreditCard creditCard);

    CreditCard findByIdAndUser(Long cardId, Long userId);

    List<CreditCard> findAllUserCreditCards(Long userId);
}
