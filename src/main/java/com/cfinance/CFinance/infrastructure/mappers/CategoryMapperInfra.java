package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapperInfra extends IMapper<CategoryEntity, Category> {

}
