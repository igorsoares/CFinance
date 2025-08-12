package com.cfinance.CFinance.presentation.mappers;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.presentation.dtos.request.TransactionInsertRequestDTO;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import com.cfinance.CFinance.presentation.dtos.response.TransactionResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    @Mapping(source = "paymentMethod", target = "paymentMethod")
    TransactionResponseDTO transactionEntityToTransactionResponseDto(Transaction transaction);

    CurrentMonthNetBalanceResponseDTO currentMonthNetBalanceToResponse(NetMonthBalance netMonthBalance);

    @Mappings({
            @Mapping(source = "creditCardId", target = "creditCard"),
            @Mapping(source = "category", target = "category"),
            @Mapping(source = "paymentMethodId", target = "paymentMethod")
    })
    Transaction transactionInsertRequestDTOToTransactionEntity(TransactionInsertRequestDTO transactionDto);

    default CreditCard creditCardFromId(Long creditCardId) {
        if (creditCardId == null) {
            return null;
        }
        return new CreditCard(creditCardId, null, null, null
                , null, null, null, null,
                null, null, null);
    }

    default Category categoryFromId(Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        return new Category(categoryId, null, null, null, null, null);
    }

    default PaymentMethod paymentMethodFromId(Long paymentMethodId) {
        if (paymentMethodId == null) {
            return null;
        }
        return new PaymentMethod(paymentMethodId, null, null, null, null);
    }


}
