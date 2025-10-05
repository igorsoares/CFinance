package com.cfinance.CFinance.presentation.dtos.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NewCreditCardRequestDTO {
    private String name;
    private String description;
    private BigDecimal totalLimit;
    private BigDecimal availableLimit;
    private BigDecimal usedLimit;
    private LocalDateTime dueDay;
    private LocalDateTime closingDay;
    private LocalDateTime dtCreated;
    private LocalDateTime dtUpdate;

    public NewCreditCardRequestDTO() {
    }


    public NewCreditCardRequestDTO(String name, String description, BigDecimal totalLimit, BigDecimal availableLimit, BigDecimal usedLimit, LocalDateTime dueDay, LocalDateTime closingDay, LocalDateTime dtCreated, LocalDateTime dtUpdate) {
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
