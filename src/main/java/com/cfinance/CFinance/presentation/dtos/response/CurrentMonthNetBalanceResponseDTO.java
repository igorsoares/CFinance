package com.cfinance.CFinance.presentation.dtos.response;

import java.math.BigDecimal;

public record CurrentMonthNetBalanceResponseDTO(
        BigDecimal totalIncome,
        BigDecimal totalExpenses,
        BigDecimal balance) {
}