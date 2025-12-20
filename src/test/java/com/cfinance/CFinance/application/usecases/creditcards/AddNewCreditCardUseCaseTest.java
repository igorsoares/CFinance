package com.cfinance.CFinance.application.usecases.creditcards;

import com.cfinance.CFinance.application.usecases.common.CreditCardCommon;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.exceptions.creditcard.CreditCardTotalLimitLessOrEqualZero;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardDescription;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardName;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.exceptions.creditcard.NullableCreditCard;
import com.cfinance.CFinance.core.exceptions.user.InvalidUserIdException;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
class AddNewCreditCardUseCaseTest {

    @InjectMocks
    private AddNewCreditCardUseCase addNewCreditCardUseCase;

    @Mock
    private CreditCardGateway creditCardGateway;

    @Test
    @DisplayName("Execute new credit card. Should throw InvalidUserIdException because the user object is null")
    void execute_userNull_shouldThrowException() {
        CreditCard creditCard = new CreditCard();
        creditCard.setUser(null);

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(InvalidUserIdException.class)
                .hasMessage("Invalid user id");

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));
    }

    @Test
    @DisplayName("Execute new credit card. Should throw Nullable due to null object")
    void execute_creditCardNull_shouldThrowNullCC() {
        CreditCard creditCard = null;

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(NullableCreditCard.class);

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));
    }

    @Test
    @DisplayName("Execute new credit card. Should throw InvalidCreditCardName due to null name")
    void execute_creditCardNameIsNull_ShouldThrowInvalidCreditCardName() {
        CreditCard creditCard = CreditCardCommon.buildDefault();
        creditCard.setName(null);

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(InvalidCreditCardName.class)
                .hasMessage("Invalid credit card name");

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));
    }

    @Test
    @DisplayName("Execute new credit card. Should throw InvalidCreditCardDescription due to null description")
    void execute_creditCardDescriptionIsNull_ShouldThrowInvalidCreditCardDescription() {
        CreditCard creditCard = CreditCardCommon.buildDefault();
        creditCard.setDescription(null);

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(InvalidCreditCardDescription.class);

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));

        Mockito.verify(creditCardGateway, Mockito.never())
                .findByUserAndName(creditCard.getUser().getId(), creditCard.getName());
    }

    @Test
    @DisplayName("Execute new credit card. Should throw InvalidCreditCardDescription due to empty description")
    void execute_creditCardDescriptionIsEmpty_ShouldThrowInvalidCreditCardDescription() {
        CreditCard creditCard = CreditCardCommon.buildDefault();
        creditCard.setDescription("");

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(InvalidCreditCardDescription.class);

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));

        Mockito.verify(creditCardGateway, Mockito.never())
                .findByUserAndName(creditCard.getUser().getId(), creditCard.getName());
    }

    @Test
    @DisplayName("Execute new credit card. Should throw CreditCardTotalLimitLessOrEqualZero due to zero total limit ")
    void execute_creditCardZeroLimit_ShouldThrowCreditCardTotalLimitLessOrEqualZero() {
        CreditCard creditCard = CreditCardCommon.buildDefault();
        creditCard.setTotalLimit(BigDecimal.ZERO);

        Assertions.assertThatThrownBy(() -> addNewCreditCardUseCase.execute(creditCard))
                .isInstanceOf(CreditCardTotalLimitLessOrEqualZero.class);

        Mockito.verify(creditCardGateway, Mockito.never())
                .saveCreditCard(Mockito.any(CreditCard.class));

        Mockito.verify(creditCardGateway, Mockito.never())
                .findByUserAndName(creditCard.getUser().getId(), creditCard.getName());
    }

}