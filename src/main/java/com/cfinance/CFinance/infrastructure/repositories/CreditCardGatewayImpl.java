package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;
import com.cfinance.CFinance.infrastructure.mappers.CreditCardMapperInfra;
import com.cfinance.CFinance.infrastructure.repositories.jpa.CreditCardRepositoryJpa;
import org.springframework.stereotype.Repository;

@Repository
public class CreditCardGatewayImpl implements CreditCardGateway {
    private final CreditCardRepositoryJpa creditCardRepositoryJpa;
    private final CreditCardMapperInfra creditCardMapperInfra;

    public CreditCardGatewayImpl(CreditCardRepositoryJpa creditCardRepositoryJpa, CreditCardMapperInfra creditCardMapperInfra) {
        this.creditCardRepositoryJpa = creditCardRepositoryJpa;
        this.creditCardMapperInfra = creditCardMapperInfra;
    }

    @Override
    public void saveCreditCard(CreditCard creditCard) {
        creditCardRepositoryJpa.save(creditCardMapperInfra.domainToEntity(creditCard));
    }
}
