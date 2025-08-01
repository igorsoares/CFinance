package com.cfinance.CFinance.core.domain;

import java.time.LocalDateTime;

public record PaymentMethod(Long id, String name, String description, Boolean active, LocalDateTime createdAt) {
}
