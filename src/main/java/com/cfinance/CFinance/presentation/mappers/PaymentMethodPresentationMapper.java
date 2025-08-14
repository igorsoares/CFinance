package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.presentation.dtos.response.PaymentMethodResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMethodPresentationMapper {
    PaymentMethodResponseDto domainToResponseDto(PaymentMethod paymentMethod);
}
