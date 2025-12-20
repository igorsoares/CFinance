package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.CreditCard;

import java.util.List;
import java.util.Optional;

public interface CreditCardGateway {
    void saveCreditCard(CreditCard creditCard);

    CreditCard findByIdAndUser(Long cardId, Long userId);

    List<CreditCard> findAllUserCreditCards(Long userId);

    Optional<CreditCard> findByUserAndName(Long id, String name);
}
