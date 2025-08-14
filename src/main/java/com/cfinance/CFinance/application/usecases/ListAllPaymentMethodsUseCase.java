package com.cfinance.CFinance.application.usecases;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;

import java.util.List;

public class ListAllPaymentMethodsUseCase {
    private PaymentMethodGateway paymentMethodGateway;

    public ListAllPaymentMethodsUseCase(PaymentMethodGateway paymentMethodGateway) {
        this.paymentMethodGateway = paymentMethodGateway;
    }

    public List<PaymentMethod> execute(){
        return paymentMethodGateway.findAll();
    }
}
