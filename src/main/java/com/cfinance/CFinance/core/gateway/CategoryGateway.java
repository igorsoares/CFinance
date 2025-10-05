package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryGateway {
    void saveCategory(Category category);

    Category findById(Long idUser, Long idCategory);

    List<Category> findAllCategoriesByUserId(Long idUser);

    Optional<Category> findCategoryByNameAndUser(String categoryName, Long idUser);
}
