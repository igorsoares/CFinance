package com.cfinance.CFinance.core.domain;

import java.time.LocalDateTime;

public class Invoice {
    private Long id;
    private Long idUser;
    private Long creditCardId;
    private LocalDateTime closingDay;
    private LocalDateTime dueDay;
    private LocalDateTime dtCreated;
    private LocalDateTime dtUpdated;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public Long getCreditCardId() {
        return creditCardId;
    }

    public void setCreditCardId(Long creditCardId) {
        this.creditCardId = creditCardId;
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
