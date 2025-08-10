package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.PaymentMethod;

public interface PaymentMethodGateway {
    PaymentMethod findById(Long id);
}
