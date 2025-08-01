package com.cfinance.CFinance.core.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CreditCard(
        Long id,
        Long idUser,
        String name,
        String description,
        BigDecimal totalLimit,
        BigDecimal availableLimit,
        BigDecimal usedLimit,
        LocalDate dueDay,
        LocalDate closingDay,
        LocalDateTime dtCreated,
        LocalDateTime dtUpdated
) {
}
