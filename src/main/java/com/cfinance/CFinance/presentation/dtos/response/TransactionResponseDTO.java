package com.cfinance.CFinance.presentation.dtos.response;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponseDTO {
    private Long id;
    private String description;
    private BigDecimal valueTransaction;
    private TransactionType type;
    private CategoryResponseDTO category;
    private LocalDateTime transactionDate;
    private PaymentMethodResponseDto paymentMethod;
    private Boolean isInstallment;
    private String installmentUUID;
    private Long installmentNumber;
    private Long totalInstallment;
    private CreditCard creditCard;
    private String observations;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TransactionResponseDTO() {
    }

    public PaymentMethodResponseDto getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethodResponseDto paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Boolean getInstallment() {
        return isInstallment;
    }

    public void setInstallment(Boolean installment) {
        isInstallment = installment;
    }

    public String getInstallmentUUID() {
        return installmentUUID;
    }

    public void setInstallmentUUID(String installmentUUID) {
        this.installmentUUID = installmentUUID;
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

    public CreditCard getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public CategoryResponseDTO getCategory() {
        return category;
    }

    public void setCategory(CategoryResponseDTO category) {
        this.category = category;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }
}
