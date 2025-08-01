package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    CurrentMonthNetBalanceResponseDTO currentMonthNetBalanceToResponse(NetMonthBalance netMonthBalance);
}
