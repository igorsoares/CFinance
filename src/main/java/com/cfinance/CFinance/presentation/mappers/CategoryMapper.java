package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.presentation.dtos.response.CategoryResponseDTO;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
public class CategoryMapper {

    public CategoryResponseDTO domainToResponseDto(Category category) {
        return new CategoryResponseDTO(category.id(), category.name(), category.description(), category.active());
    }


}
