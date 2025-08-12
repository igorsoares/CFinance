package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.persistence.TransactionEntity;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransactionMapperInfra {
    CurrentMonthNetBalanceResponseDTO currentMonthNetBalanceToResponse(NetMonthBalance netMonthBalance);

    @Mapping(source = "category", target = "category")
    TransactionEntity domainToEntity(Transaction transaction);

    @Mapping(source = "category", target = "category")
    Transaction entityToDomain(TransactionEntity transactionEntity);
}
