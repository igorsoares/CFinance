package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Invoice;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InvoiceMapperInfra extends IMapper<InvoiceEntity, Invoice> {
}
