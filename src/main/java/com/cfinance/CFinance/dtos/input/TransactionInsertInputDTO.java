package com.cfinance.CFinance.dtos.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionInsertInputDTO {
    @NotBlank(message = "Description is required.")
    private String description;
    @NotNull(message = "Value of transaction is required.")
    @PositiveOrZero(message = "Transaction value must be zero or positive.")
    private BigDecimal value;
    private String type;
    @NotNull(message = "Category is required.")
    private Long category;
    @NotNull(message = "Date of transaction is required.")
    private LocalDate dateTransaction;
    @NotNull(message = "Payment method is required.")
    private Long paymentMethodId;
    private String observations;
}
