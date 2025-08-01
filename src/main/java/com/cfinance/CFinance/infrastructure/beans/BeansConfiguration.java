package com.cfinance.CFinance.infrastructure.beans;

import com.cfinance.CFinance.application.usecases.category.ListAllCategoriesByUserUsecase;
import com.cfinance.CFinance.application.usecases.transaction.CreateTransactionUseCase;
import com.cfinance.CFinance.application.usecases.transaction.CurrentMonthTransactionSummaryUseCase;
import com.cfinance.CFinance.application.usecases.transaction.NetBalanceByMonthAndYearUseCase;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfiguration {

    @Bean
    public CreateTransactionUseCase createTransactionUseCase(TransactionGateway transactionGateway) {
        return new CreateTransactionUseCase(transactionGateway);
    }

    @Bean
    public ListAllCategoriesByUserUsecase listAllCategoriesByUserUsecase(CategoryGateway categoryGateway) {
        return new ListAllCategoriesByUserUsecase(categoryGateway);
    }

    @Bean
    public CurrentMonthTransactionSummaryUseCase currentMonthTransactionSummaryUseCase(TransactionGateway transactionGateway){
        return new CurrentMonthTransactionSummaryUseCase(transactionGateway);
    }

    @Bean
    public NetBalanceByMonthAndYearUseCase netBalanceByMonthAndYearUseCase(TransactionGateway transactionGateway){
        return new NetBalanceByMonthAndYearUseCase(transactionGateway);
    }

}
