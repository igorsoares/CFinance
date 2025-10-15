package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CreditCardMapperInfra.class})
public interface InvoiceMapperInfra extends IMapper<InvoiceEntity, Invoice> {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "user", target = "user")
    @Mapping(source = "creditCard", target = "creditCard")
    @Mapping(source = "paid",target = "paid")
    InvoiceEntity toEntity(Invoice invoice);
}
