package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.persistence.TransactionEntity;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapperInfra extends IMapper<TransactionEntity, Transaction> {
}
