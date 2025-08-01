package com.cfinance.CFinance.core.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record Transaction(
        Long id, String description, BigDecimal value, String type, Category category
        , LocalDate dateTransaction, PaymentMethod paymentMethod
        , Boolean isInstallment, String installmentUUID
        , Long installmentNumber, Long totalInstallment, CreditCard creditCard
        , String observations, LocalDateTime createdAt, LocalDateTime updatedAt
) {
}
