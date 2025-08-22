package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.application.usecases.interfaces.IAddNewCreditCard;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.exceptions.InvalidUserIdException;
import com.cfinance.CFinance.core.exceptions.creditcard.CreditCardTotalLimitLessOrEqualZero;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardDescription;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardName;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidUsedLimitCreditCard;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;

import java.math.BigDecimal;

public class AddNewCreditCardUseCase implements IAddNewCreditCard {
    private final CreditCardGateway creditCardGateway;

    public AddNewCreditCardUseCase(CreditCardGateway creditCardGateway) {
        this.creditCardGateway = creditCardGateway;
    }

    @Override
    public void execute(CreditCard creditCard) {
        if (creditCard.getUser() == null || creditCard.getUser().getId() == null) {
            throw new InvalidUserIdException("Invalid user id");
        }

        if (creditCard.getName().isEmpty()) {
            throw new InvalidCreditCardName();
        }

        if (creditCard.getDescription().isEmpty()) {
            throw new InvalidCreditCardDescription();
        }

        if (creditCard.getTotalLimit().compareTo(BigDecimal.ONE) < 0) {
            throw new CreditCardTotalLimitLessOrEqualZero();
        }

        if (creditCard.getUsedLimit().compareTo(BigDecimal.ZERO) == -1) {
            throw new InvalidUsedLimitCreditCard();
        }

        // TODO add more validations (due and closing day)

        creditCardGateway.saveCreditCard(creditCard);
    }
}
