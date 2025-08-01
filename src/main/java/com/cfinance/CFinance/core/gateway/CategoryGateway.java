package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Category;

import java.util.List;

public interface CategoryGateway {
    List<Category> findAllCategoriesByUserId(Long idUser);
    Category saveCategoryByUser(Long idUser, Category category);
}
