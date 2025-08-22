package com.cfinance.CFinance.application.usecases.interfaces;

import com.cfinance.CFinance.core.domain.PaymentMethod;

import java.util.List;

public interface IListAllPaymentMethods {
    List<PaymentMethod> execute();
}
