package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.application.usecases.interfaces.IAddNewCreditCard;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.exceptions.creditcard.*;
import com.cfinance.CFinance.core.exceptions.user.InvalidUserIdException;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;

import java.math.BigDecimal;
import java.util.Optional;

public class AddNewCreditCardUseCase implements IAddNewCreditCard {
    private final CreditCardGateway creditCardGateway;

    public AddNewCreditCardUseCase(CreditCardGateway creditCardGateway) {
        this.creditCardGateway = creditCardGateway;
    }

    @Override
    public void execute(CreditCard creditCard) {
        if (creditCard == null) {
            throw new NullableCreditCard();
        }

        if (creditCard.getUser() == null || creditCard.getUser().getId() == null) {
            throw new InvalidUserIdException("Invalid user id");
        }

        if (creditCard.getName() == null || creditCard.getName().isEmpty()) {
            throw new InvalidCreditCardName();
        }

        if (creditCard.getDescription() == null || creditCard.getDescription().isEmpty()) {
            throw new InvalidCreditCardDescription();
        }

        if (creditCard.getTotalLimit().compareTo(BigDecimal.ONE) < 0) {
            throw new CreditCardTotalLimitLessOrEqualZero();
        }

        if (creditCard.getUsedLimit().compareTo(BigDecimal.ZERO) == -1) {
            throw new InvalidUsedLimitCreditCard();
        }

        Optional<CreditCard> creditCardOptional = creditCardGateway.findByUserAndName(creditCard.getUser().getId(), creditCard.getName());

        if (creditCardOptional.isPresent()) {
            throw new CreditCardAlreadyExists();
        }

        creditCardGateway.saveCreditCard(creditCard);
    }
}
