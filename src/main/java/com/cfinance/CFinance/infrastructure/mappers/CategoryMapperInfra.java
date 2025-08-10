package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public class CategoryMapperInfra {

    public Category entityToDomain(CategoryEntity categoryEntity) {
        Category category = new Category(categoryEntity.getId(), categoryEntity.getUserId(), categoryEntity.getName(), categoryEntity.getDescription(), categoryEntity.getActive(), categoryEntity.getCreatedAt());
        return category;
    }

}
