package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.application.usecases.interfaces.IAllUserCreditCardsUseCase;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.exceptions.user.InvalidUserIdException;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;

import java.util.List;

public class AllUserCreditCardsUseCase implements IAllUserCreditCardsUseCase {
    private final CreditCardGateway creditCardGateway;

    public AllUserCreditCardsUseCase(CreditCardGateway creditCardGateway) {
        this.creditCardGateway = creditCardGateway;
    }


    @Override
    public List<CreditCard> execute(User user) {
        if (user == null || user.getId() == null) {
            throw new InvalidUserIdException();
        }

        return creditCardGateway.findAllUserCreditCards(user.getId());
    }
}
