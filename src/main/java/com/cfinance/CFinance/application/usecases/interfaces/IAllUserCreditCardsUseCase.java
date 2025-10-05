package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.User;

import java.util.List;

public interface IAllUserCreditCardsUseCase {
    List<CreditCard> execute(User user);
}
