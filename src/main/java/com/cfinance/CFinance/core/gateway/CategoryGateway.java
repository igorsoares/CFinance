package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Category;

import java.util.List;

public interface CategoryGateway {
    Category saveCategoryByUser(Long idUser, Category category);
    Category findById(Long idUser, Long idCategory);
    List<Category> findAllCategoriesByUserId(Long idUser);
}
