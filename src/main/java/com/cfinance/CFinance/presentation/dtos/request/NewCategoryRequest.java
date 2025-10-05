package com.cfinance.CFinance.presentation.dtos.request;

public record NewCategoryRequest(
        Long userId,
        String name,
        String description,
        Boolean active
) {
}
