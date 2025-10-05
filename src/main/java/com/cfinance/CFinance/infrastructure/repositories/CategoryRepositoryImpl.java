package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.infrastructure.mappers.CategoryMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.CategoryRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CategoryRepositoryImpl implements CategoryGateway {

    private final CategoryRepositoryJpa categoryRepositoryJpa;
    private final CategoryMapperInfra categoryMapper;

    public CategoryRepositoryImpl(CategoryRepositoryJpa categoryRepositoryJpa, CategoryMapperInfra categoryMapper) {
        this.categoryRepositoryJpa = categoryRepositoryJpa;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public Category findById(Long idUser, Long idCategory) {
        Optional<CategoryEntity> categoryEntityOptional = categoryRepositoryJpa.findById(idCategory);
        return categoryEntityOptional.map(categoryMapper::entityToDomain).orElse(null);
    }

    @Override
    public List<Category> findAllCategoriesByUserId(Long idUser) {
        List<CategoryEntity> categoryEntities = categoryRepositoryJpa.findAllByUserId(idUser);

        if (categoryEntities.isEmpty())
            return new ArrayList<>();

        return categoryEntities.stream().map(categoryMapper::entityToDomain).toList();
    }

    @Override
    public Optional<Category> findCategoryByNameAndUser(String categoryName, Long idUser) {
        return this.categoryRepositoryJpa.findByCategoryNameAndUserId(categoryName, idUser).map(categoryMapper::entityToDomain);
    }

    @Override
    public void saveCategory(Category category) {
        this.categoryRepositoryJpa.save(categoryMapper.domainToEntity(category));
    }
}
