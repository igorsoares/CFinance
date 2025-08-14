package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.PaymentMethodEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMethodMapperInfra extends IMapper<PaymentMethodEntity, PaymentMethod> {
}
