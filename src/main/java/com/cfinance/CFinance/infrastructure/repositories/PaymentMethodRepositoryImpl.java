package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;
import com.cfinance.CFinance.infrastructure.mappers.PaymentMethodMapperInfra;
import com.cfinance.CFinance.infrastructure.repositories.jpa.PaymentMethodRepositoryJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PaymentMethodRepositoryImpl implements PaymentMethodGateway {

    @Autowired
    private PaymentMethodRepositoryJpa paymentMethodRepositoryJpa;
    @Autowired
    private PaymentMethodMapperInfra paymentMethodMapperInfra;

    @Override
    public PaymentMethod findById(Long id) {
        return paymentMethodRepositoryJpa.findById(id).map(paymentMethodMapperInfra::entityToDomain).orElse(null);
    }
}
