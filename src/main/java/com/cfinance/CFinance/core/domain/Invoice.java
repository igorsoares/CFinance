package com.cfinance.CFinance.core.domain;

import java.time.LocalDateTime;

public class Invoice {
    private Long id;
    private User user;
    private CreditCard creditCard;
    private Boolean paid;
    private LocalDateTime closingDay;
    private LocalDateTime dueDay;
    private LocalDateTime dtCreated;
    private LocalDateTime dtUpdated;

    public Boolean getPaid() {
        return paid;
    }

    public void setPaid(Boolean paid) {
        this.paid = paid;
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

    public CreditCard getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    public LocalDateTime getClosingDay() {
        return closingDay;
    }

    public void setClosingDay(LocalDateTime closingDay) {
        this.closingDay = closingDay;
    }

    public LocalDateTime getDueDay() {
        return dueDay;
    }

    public void setDueDay(LocalDateTime dueDay) {
        this.dueDay = dueDay;
    }

    public LocalDateTime getDtCreated() {
        return dtCreated;
    }

    public void setDtCreated(LocalDateTime dtCreated) {
        this.dtCreated = dtCreated;
    }

    public LocalDateTime getDtUpdated() {
        return dtUpdated;
    }

    public void setDtUpdated(LocalDateTime dtUpdated) {
        this.dtUpdated = dtUpdated;
    }
}
