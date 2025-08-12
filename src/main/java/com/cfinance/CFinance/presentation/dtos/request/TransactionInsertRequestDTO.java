package com.cfinance.CFinance.presentation.dtos.request;

import com.cfinance.CFinance.core.domain.enums.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TransactionInsertRequestDTO {
    @NotBlank(message = "Description is required.")
    private String description;
    @NotNull(message = "Value of transaction is required.")
    @PositiveOrZero(message = "Transaction value must be zero or positive.")
    private BigDecimal valueTransaction;
    @NotNull(message = "Transaction type is required.")
    private TransactionType type;
    @NotNull(message = "Category is required.")
    private Long category;
    @NotNull(message = "Date of transaction is required.")
    private LocalDateTime transactionDate;
    @NotNull(message = "Payment method is required.")
    private Long paymentMethodId;
    @NotNull(message = "'Is installment' is required.")
    private Boolean isInstallment;
    private Long installmentNumber;
    private Long totalInstallment;
    private Long creditCardId;
    private String observations;

    public TransactionInsertRequestDTO() {
    }

    public TransactionInsertRequestDTO(String description, BigDecimal valueTransaction, TransactionType type, Long category, LocalDateTime transactionDate, Long paymentMethodId, Boolean isInstallment, Long installmentNumber, Long totalInstallment, Long creditCardId, String observations) {
        this.description = description;
        this.valueTransaction = valueTransaction;
        this.type = type;
        this.category = category;
        this.transactionDate = transactionDate;
        this.paymentMethodId = paymentMethodId;
        this.isInstallment = isInstallment;
        this.installmentNumber = installmentNumber;
        this.totalInstallment = totalInstallment;
        this.creditCardId = creditCardId;
        this.observations = observations;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getValueTransaction() {
        return valueTransaction;
    }

    public void setValueTransaction(BigDecimal valueTransaction) {
        this.valueTransaction = valueTransaction;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public Long getCategory() {
        return category;
    }

    public void setCategory(Long category) {
        this.category = category;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public Long getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(Long paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public Boolean getInstallment() {
        return isInstallment;
    }

    public void setInstallment(Boolean installment) {
        isInstallment = installment;
    }

    public Long getInstallmentNumber() {
        return installmentNumber;
    }

    public void setInstallmentNumber(Long installmentNumber) {
        this.installmentNumber = installmentNumber;
    }

    public Long getTotalInstallment() {
        return totalInstallment;
    }

    public void setTotalInstallment(Long totalInstallment) {
        this.totalInstallment = totalInstallment;
    }

    public Long getCreditCardId() {
        return creditCardId;
    }

    public void setCreditCardId(Long creditCardId) {
        this.creditCardId = creditCardId;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
