package com.cfinance.CFinance.core.domain;

import java.time.LocalDateTime;

public record Category(Long id, Long idUser, String name, String description, Boolean active, LocalDateTime createdAt) {
}
