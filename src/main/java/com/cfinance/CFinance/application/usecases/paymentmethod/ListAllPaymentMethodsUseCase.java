package com.cfinance.CFinance.application.usecases.paymentmethod;

import com.cfinance.CFinance.application.usecases.interfaces.IListAllPaymentMethods;
import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;

import java.util.List;

public class ListAllPaymentMethodsUseCase implements IListAllPaymentMethods {
    private final PaymentMethodGateway paymentMethodGateway;

    public ListAllPaymentMethodsUseCase(PaymentMethodGateway paymentMethodGateway) {
        this.paymentMethodGateway = paymentMethodGateway;
    }

    @Override
    public List<PaymentMethod> execute() {
        return paymentMethodGateway.findAll();
    }
}
