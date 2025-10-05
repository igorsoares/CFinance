package com.cfinance.CFinance.core.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CreditCard {
    private Long id;
    private User user;
    private String name;
    private String description;
    private BigDecimal totalLimit;
    private BigDecimal availableLimit;
    private BigDecimal usedLimit;
    private LocalDateTime dueDay;
    private LocalDateTime closingDay;
    private LocalDateTime dtCreated;
    private LocalDateTime dtUpdate;

    public CreditCard() {
    }

    public CreditCard(Long id) {
        this.id = id;
    }

    public CreditCard(Long id, User user, String name, String description, BigDecimal totalLimit, BigDecimal availableLimit, BigDecimal usedLimit, LocalDateTime dueDay, LocalDateTime closingDay, LocalDateTime dtCreated, LocalDateTime dtUpdate) {
        this.id = id;
        this.user = user;
        this.name = name;
        this.description = description;
        this.totalLimit = totalLimit;
        this.availableLimit = availableLimit;
        this.usedLimit = usedLimit;
        this.dueDay = dueDay;
        this.closingDay = closingDay;
        this.dtCreated = dtCreated;
        this.dtUpdate = dtUpdate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getTotalLimit() {
        return totalLimit;
    }

    public void setTotalLimit(BigDecimal totalLimit) {
        this.totalLimit = totalLimit;
    }

    public BigDecimal getAvailableLimit() {
        return availableLimit;
    }

    public void setAvailableLimit(BigDecimal availableLimit) {
        this.availableLimit = availableLimit;
    }

    public BigDecimal getUsedLimit() {
        return usedLimit;
    }

    public void setUsedLimit(BigDecimal usedLimit) {
        this.usedLimit = usedLimit;
    }

    public LocalDateTime getDueDay() {
        return dueDay;
    }

    public void setDueDay(LocalDateTime dueDay) {
        this.dueDay = dueDay;
    }

    public LocalDateTime getClosingDay() {
        return closingDay;
    }

    public void setClosingDay(LocalDateTime closingDay) {
        this.closingDay = closingDay;
    }

    public LocalDateTime getDtCreated() {
        return dtCreated;
    }

    public void setDtCreated(LocalDateTime dtCreated) {
        this.dtCreated = dtCreated;
    }

    public LocalDateTime getDtUpdate() {
        return dtUpdate;
    }

    public void setDtUpdate(LocalDateTime dtUpdate) {
        this.dtUpdate = dtUpdate;
    }
}
