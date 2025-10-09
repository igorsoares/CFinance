package com.cfinance.CFinance.core.domain;

import com.cfinance.CFinance.core.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {

    private Long id;
    private String description;
    private BigDecimal valueTransaction;
    private TransactionType type;
    private User user;
    private Category category;
    private LocalDateTime transactionDate;
    private PaymentMethod paymentMethod;
    private Invoice invoice;
    private Boolean isInstallment;
    private String installmentUUID;
    private Long installmentNumber;
    private Long totalInstallment;
    private CreditCard creditCard;
    private String observations;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Transaction() {
    }

    public Transaction(Transaction transaction) {
        this.id = transaction.getId();
        this.description = transaction.getDescription();
        this.valueTransaction = transaction.getValueTransaction();
        this.type = transaction.getType();
        this.user = transaction.getUser();
        this.category = transaction.getCategory();
        this.transactionDate = transaction.getTransactionDate();
        this.paymentMethod = transaction.getPaymentMethod();
        this.isInstallment = transaction.isInstallment;
        this.installmentUUID = transaction.getInstallmentUUID();
        this.installmentNumber = transaction.getInstallmentNumber();
        this.totalInstallment = transaction.getTotalInstallment();
        this.creditCard = transaction.getCreditCard();
        this.observations = transaction.getObservations();
        this.createdAt = transaction.getCreatedAt();
        this.updatedAt = transaction.getUpdatedAt();
        this.invoice = transaction.getInvoice();
    }

    public Transaction(Long id, String description, BigDecimal valueTransaction, TransactionType type, User user, Category category, LocalDateTime transactionDate, PaymentMethod paymentMethod, Boolean isInstallment, String installmentUUID, Long installmentNumber, Long totalInstallment, CreditCard creditCard, String observations, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.valueTransaction = valueTransaction;
        this.type = type;
        this.user = user;
        this.category = category;
        this.transactionDate = transactionDate;
        this.paymentMethod = paymentMethod;
        this.isInstallment = isInstallment;
        this.installmentUUID = installmentUUID;
        this.installmentNumber = installmentNumber;
        this.totalInstallment = totalInstallment;
        this.creditCard = creditCard;
        this.observations = observations;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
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
}
