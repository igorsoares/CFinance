package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.presentation.dtos.request.NewCreditCardRequestDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CreditCardPresentationMapper {
    CreditCard requestDtoToDomain(NewCreditCardRequestDTO newCreditCardRequestDTO);
}
