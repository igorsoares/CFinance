package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;
import com.cfinance.CFinance.infrastructure.mappers.PaymentMethodMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.PaymentMethodEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.PaymentMethodRepositoryJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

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
