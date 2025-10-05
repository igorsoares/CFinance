package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.TransactionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapperInfra.class})
public interface TransactionMapperInfra extends IMapper<TransactionEntity, Transaction> {
}
