package com.cfinance.CFinance.presentation.dtos.response.creditcard;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AllCreditCardByUserDTO(
        Long id,
        String name,
        String description,
        BigDecimal totalLimit,
        BigDecimal availableLimit,
        LocalDateTime dueDay,
        LocalDateTime closingDay,
        LocalDateTime dtCreated
) {
}
