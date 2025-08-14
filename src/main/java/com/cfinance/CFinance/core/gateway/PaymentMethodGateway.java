package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.PaymentMethod;

import java.util.List;

public interface PaymentMethodGateway {
    PaymentMethod findById(Long id);

    List<PaymentMethod> findAll();
}
