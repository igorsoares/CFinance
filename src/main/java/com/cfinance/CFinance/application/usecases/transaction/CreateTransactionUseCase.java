package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.ICreateTransaction;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.exceptions.InvalidPaymentMethod;
import com.cfinance.CFinance.core.exceptions.category.CategoryDoesNotExists;
import com.cfinance.CFinance.core.exceptions.category.DisabledCategoryException;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;
import com.cfinance.CFinance.core.gateway.TransactionGateway;

import java.time.LocalDateTime;

public class CreateTransactionUseCase implements ICreateTransaction {
    private final TransactionGateway transactionGateway;
    private final CategoryGateway categoryGateway;
    private final PaymentMethodGateway paymentMethodGateway;


    public CreateTransactionUseCase(TransactionGateway transactionGateway, CategoryGateway categoryGateway
            , PaymentMethodGateway paymentMethodGateway) {
        this.transactionGateway = transactionGateway;
        this.categoryGateway = categoryGateway;
        this.paymentMethodGateway = paymentMethodGateway;
    }

    @Override
    public void execute(Transaction transaction) {
        if (transaction.getTransactionDate() == null) {
            transaction.setTransactionDate(LocalDateTime.now());
        }

        transaction.setCategory(checkCategory(transaction));
        transaction.setPaymentMethod(checkPaymentMethod(transaction.getPaymentMethod().getId()));
        if (transaction.getInstallment()) {
            checkIsInstallment(transaction);
        }

        transactionGateway.save(transaction);
    }

    private void checkIsInstallment(Transaction transaction) {
        // TODO check installment. Valid credit card (As well as limit etc).


    }

    private PaymentMethod checkPaymentMethod(Long paymentId) {
        if (paymentId == null) {
            throw new InvalidPaymentMethod();
        }

        PaymentMethod paymentMethod = paymentMethodGateway.findById(paymentId);

        if (paymentMethod == null) {
            throw new InvalidPaymentMethod("Payment method does not exists.");
        }

        return paymentMethod;
    }

    private Category checkCategory(Transaction transaction) {
        Category category = categoryGateway.findById(transaction.getUser().getId(), transaction.getCategory().getId());

        if (category != null && !category.getActive()) {
            throw new DisabledCategoryException();
        } else if (category == null) {
            throw new CategoryDoesNotExists();
        }

        return category;
    }

}
