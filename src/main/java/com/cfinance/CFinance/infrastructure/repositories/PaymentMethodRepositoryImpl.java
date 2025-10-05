package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;
import com.cfinance.CFinance.infrastructure.mappers.PaymentMethodMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.PaymentMethodEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.PaymentMethodRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PaymentMethodRepositoryImpl implements PaymentMethodGateway {

    private final PaymentMethodRepositoryJpa paymentMethodRepositoryJpa;
    private final PaymentMethodMapperInfra paymentMethodMapperInfra;

    public PaymentMethodRepositoryImpl(PaymentMethodRepositoryJpa paymentMethodRepositoryJpa, PaymentMethodMapperInfra paymentMethodMapperInfra) {
        this.paymentMethodRepositoryJpa = paymentMethodRepositoryJpa;
        this.paymentMethodMapperInfra = paymentMethodMapperInfra;
    }

    @Override
    public PaymentMethod findById(Long id) {
        return paymentMethodRepositoryJpa.findById(id).map(paymentMethodMapperInfra::entityToDomain).orElse(null);
    }

    @Override
    public List<PaymentMethod> findAll() {
        List<PaymentMethodEntity> paymentMethods = paymentMethodRepositoryJpa.findAll();
        if (paymentMethods.isEmpty())
            return new ArrayList<>();
        return paymentMethods
                .stream()
                .map(paymentMethodMapperInfra::entityToDomain)
                .toList();
    }
}
