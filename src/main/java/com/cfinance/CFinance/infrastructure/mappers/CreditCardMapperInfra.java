package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.CreditCardEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreditCardMapperInfra extends IMapper<CreditCardEntity, CreditCard> {
}
