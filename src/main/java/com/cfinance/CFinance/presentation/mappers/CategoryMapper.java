package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.presentation.dtos.response.CategoryResponseDTO;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public class CategoryMapper {

    public Category entityToDomain(CategoryEntity categoryEntity) {
        Category category = new Category(categoryEntity.getId(), categoryEntity.getUserId(), categoryEntity.getName(), categoryEntity.getDescription(), categoryEntity.getActive(), categoryEntity.getCreatedAt());
        return category;
    }

    public CategoryResponseDTO domainToResponseDto(Category category) {
        return new CategoryResponseDTO(category.id(), category.name(), category.description(), category.active());
    }


}
