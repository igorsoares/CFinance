package com.cfinance.CFinance.infrastructure.configuration;

import com.cfinance.CFinance.application.usecases.category.ListAllCategoriesByUserUsecase;
import com.cfinance.CFinance.application.usecases.creditcards.AddNewCreditCardUseCase;
import com.cfinance.CFinance.application.usecases.interfaces.IAuthService;
import com.cfinance.CFinance.application.usecases.interfaces.IPasswordEncrypter;
import com.cfinance.CFinance.application.usecases.paymentmethod.ListAllPaymentMethodsUseCase;
import com.cfinance.CFinance.application.usecases.transaction.CreateTransactionUseCase;
import com.cfinance.CFinance.application.usecases.transaction.CurrentMonthTransactionSummaryUseCase;
import com.cfinance.CFinance.application.usecases.transaction.GetCurrentMonthTransactionsUseCase;
import com.cfinance.CFinance.application.usecases.transaction.NetBalanceByMonthAndYearUseCase;
import com.cfinance.CFinance.application.usecases.user.AuthenticationUseCase;
import com.cfinance.CFinance.application.usecases.user.CreateCommonUserAccountUseCase;
import com.cfinance.CFinance.core.domain.interfaces.IPasswordValidation;
import com.cfinance.CFinance.core.domain.services.PasswordValidator;
import com.cfinance.CFinance.core.gateway.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeansConfiguration {

    @Bean
    public CreateTransactionUseCase createTransactionUseCase(TransactionGateway transactionGateway, CategoryGateway categoryGateway
            , PaymentMethodGateway paymentMethodGateway) {
        return new CreateTransactionUseCase(transactionGateway, categoryGateway, paymentMethodGateway);
    }

    @Bean
    public ListAllCategoriesByUserUsecase listAllCategoriesByUserUsecase(CategoryGateway categoryGateway) {
        return new ListAllCategoriesByUserUsecase(categoryGateway);
    }

    @Bean
    public CurrentMonthTransactionSummaryUseCase currentMonthTransactionSummaryUseCase(TransactionGateway transactionGateway) {
        return new CurrentMonthTransactionSummaryUseCase(transactionGateway);
    }

    @Bean
    public NetBalanceByMonthAndYearUseCase netBalanceByMonthAndYearUseCase(TransactionGateway transactionGateway) {
        return new NetBalanceByMonthAndYearUseCase(transactionGateway);
    }

    @Bean
    public GetCurrentMonthTransactionsUseCase getCurrentMonthTransactionsUseCase(TransactionGateway transactionGateway) {
        return new GetCurrentMonthTransactionsUseCase(transactionGateway);
    }

    @Bean
    public ListAllPaymentMethodsUseCase listAllPaymentMethodsUseCase(PaymentMethodGateway paymentMethodGateway) {
        return new ListAllPaymentMethodsUseCase(paymentMethodGateway);
    }

    @Bean
    public AddNewCreditCardUseCase addNewCreditCardUseCase(CreditCardGateway creditCardGateway) {
        return new AddNewCreditCardUseCase(creditCardGateway);
    }

    @Bean
    public AuthenticationUseCase authenticationUseCase(IAuthService authService) {
        return new AuthenticationUseCase(authService);
    }

    @Bean
    public IPasswordValidation iPasswordValidation() {
        return new PasswordValidator();
    }

    @Bean
    public CreateCommonUserAccountUseCase createCommonUserAccountUseCase(UserGateway userGateway, IPasswordEncrypter passwordEncrypter, IPasswordValidation IPasswordValidation) {
        return new CreateCommonUserAccountUseCase(userGateway, passwordEncrypter, IPasswordValidation);
    }
}
