package com.cfinance.CFinance.presentation.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionInsertRequestDTO(
        @NotBlank(message = "Description is required.") String description,
        @NotNull(message = "Value of transaction is required.") @PositiveOrZero(message = "Transaction value must be zero or positive.") BigDecimal value,
        String type,
        @NotNull(message = "Category is required.") Long category,
        @NotNull(message = "Date of transaction is required.") LocalDate dateTransaction,
        @NotNull(message = "Payment method is required.") Long paymentMethodId,
        String observations
) {
}
