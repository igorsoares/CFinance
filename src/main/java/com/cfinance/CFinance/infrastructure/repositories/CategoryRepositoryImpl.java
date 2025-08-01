package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.CategoryRepositoryJpa;
import com.cfinance.CFinance.presentation.mappers.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CategoryRepositoryImpl implements CategoryGateway {

    @Autowired
    private CategoryRepositoryJpa categoryRepositoryJpa;
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public List<Category> findAllCategoriesByUserId(Long idUser) {
        List<CategoryEntity> categoryEntities = categoryRepositoryJpa.findAllByUserId(idUser);

        if (categoryEntities.isEmpty())
            return new ArrayList<>();

        return categoryEntities.stream().map(categoryMapper::entityToDomain).toList();
    }

    @Override
    public Category saveCategoryByUser(Long idUser, Category category) {
        return null;
    }
}
