package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.presentation.dtos.request.NewCategoryRequest;
import com.cfinance.CFinance.presentation.dtos.response.CategoryResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryPresentationMapper {
    CategoryResponseDTO domainToResponseDto(Category category);

    Category newCategoryRequestToDomain(NewCategoryRequest newCategoryRequest);
}
