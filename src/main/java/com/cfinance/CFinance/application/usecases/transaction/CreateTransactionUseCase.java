package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.ICreateTransaction;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.core.domain.PaymentMethod;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.enums.Categories;
import com.cfinance.CFinance.core.domain.interfaces.TransactionUniqueIdentifier;
import com.cfinance.CFinance.core.exceptions.InvalidPaymentMethod;
import com.cfinance.CFinance.core.exceptions.category.CategoryDoesNotExists;
import com.cfinance.CFinance.core.exceptions.category.DisabledCategoryException;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardOwner;
import com.cfinance.CFinance.core.exceptions.creditcard.UnavailableLimit;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.core.gateway.CreditCardGateway;
import com.cfinance.CFinance.core.gateway.PaymentMethodGateway;
import com.cfinance.CFinance.core.gateway.TransactionGateway;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CreateTransactionUseCase implements ICreateTransaction {
    private final TransactionGateway transactionGateway;
    private final CategoryGateway categoryGateway;
    private final PaymentMethodGateway paymentMethodGateway;
    private final CreditCardGateway creditCardGateway;
    private final TransactionUniqueIdentifier transactionUniqueIdentifier;


    public CreateTransactionUseCase(TransactionGateway transactionGateway, CategoryGateway categoryGateway
            , PaymentMethodGateway paymentMethodGateway, CreditCardGateway creditCardGateway, TransactionUniqueIdentifier transactionUniqueIdentifier) {
        this.transactionGateway = transactionGateway;
        this.categoryGateway = categoryGateway;
        this.paymentMethodGateway = paymentMethodGateway;
        this.creditCardGateway = creditCardGateway;
        this.transactionUniqueIdentifier = transactionUniqueIdentifier;
    }

    @Override
    public void execute(Transaction transaction) {
        if (transaction.getTransactionDate() == null) {
            transaction.setTransactionDate(LocalDateTime.now());
        }

        if (ObjectUtils.isEmpty(transaction.getObservations())) {
            transaction.setObservations(null);
        }

        transaction.setCategory(checkCategory(transaction));
        transaction.setPaymentMethod(checkPaymentMethod(transaction.getPaymentMethod().getId()));
        if (transaction.getInstallment()) {
            checkIsInstallment(transaction);
            return;
        }

        transactionGateway.save(transaction);
    }

    /**
     * This method check installments
     *
     * @param transaction
     */
    private void checkIsInstallment(Transaction transaction) {
        LocalDateTime now = LocalDateTime.now();
        int scale = 2;
        CreditCard creditCard = creditCardGateway.findByIdAndUser(transaction.getCreditCard().getId(), transaction.getUser().getId());

        if (creditCard == null) {
            throw new InvalidCreditCardOwner();
        }

        LocalDateTime nextClosingDay = creditCard.getClosingDay();

        BigDecimal newCreditCardAvailableLimit = creditCard.getAvailableLimit().subtract(transaction.getValueTransaction());

        Boolean creditCardUnavailableLimit = creditCard.getAvailableLimit().compareTo(BigDecimal.ZERO) <= 0;

        Boolean checkNewCreditCardLimitOfNewTransaction = newCreditCardAvailableLimit.compareTo(BigDecimal.ZERO) <= 0;

        if (creditCardUnavailableLimit || checkNewCreditCardLimitOfNewTransaction) {
            throw new UnavailableLimit("You have no limit available.");
        }

        // TODO every time that a invoice is paid, it should sum at the available limit.
        creditCard.setAvailableLimit(newCreditCardAvailableLimit);

        BigDecimal pricePerMonth = transaction.getValueTransaction().divide(BigDecimal.valueOf(transaction.getTotalInstallment()), scale, RoundingMode.HALF_UP);


        List<Transaction> newInstallmentsTransactions = createAllInstallments(transaction, now, nextClosingDay, pricePerMonth);

        transactionGateway.saveAll(newInstallmentsTransactions);
        creditCardGateway.saveCreditCard(creditCard);
    }

    private List<Transaction> createAllInstallments(Transaction transaction, LocalDateTime now, LocalDateTime nextClosingDay, BigDecimal pricePerMonth) {
        List<Transaction> newInstallmentsTransactions = new ArrayList<>();
        Long totalInstallment = transaction.getTotalInstallment();
        String uniqueIdentifier = transactionUniqueIdentifier.generate();
        /*
         * Installment of one month only
         */
        if (transaction.getInstallmentNumber().equals(totalInstallment)) {
            newInstallmentsTransactions.add(
                    generateUnitInstallment(transaction, now, nextClosingDay, pricePerMonth, transaction.getInstallmentNumber(), totalInstallment, uniqueIdentifier)
            );
        } else {
            createMoreThanOneInstallment(transaction, now, nextClosingDay, pricePerMonth, totalInstallment, newInstallmentsTransactions, uniqueIdentifier);
        }


        return newInstallmentsTransactions;
    }

    /**
     * This method is separated from {@code createAllInstallments} because it has the business logic of last installment value
     * (If the number of total installments is greater than one)
     *
     * @param transaction
     * @param now
     * @param nextClosingDay
     * @param pricePerMonth
     * @param totalInstallment
     * @param newInstallmentsTransactions
     * @param identifier
     */
    private void createMoreThanOneInstallment(Transaction transaction, LocalDateTime now, LocalDateTime nextClosingDay, BigDecimal pricePerMonth
            , Long totalInstallment, List<Transaction> newInstallmentsTransactions, String identifier) {
        for (Long amountTransactions = 1L; amountTransactions < totalInstallment; amountTransactions++) {
            Transaction transactionPerMonth = generateUnitInstallment(transaction, now, nextClosingDay, pricePerMonth, amountTransactions, totalInstallment, identifier);
            nextClosingDay = transactionPerMonth.getTransactionDate();
            newInstallmentsTransactions.add(transactionPerMonth);
        }

        /*
         * Calculate last installment value
         */
        if (totalInstallment > 1) {
            BigDecimal lastInstallmentValue = transaction.getValueTransaction().subtract(BigDecimal.valueOf(totalInstallment - 1).multiply(pricePerMonth));

            Transaction lastMonthTransaction = generateUnitInstallment(transaction, now, nextClosingDay, lastInstallmentValue, totalInstallment, totalInstallment, identifier);

            newInstallmentsTransactions.add(lastMonthTransaction);
        }
    }

    // TODO implementar aqui
    private void checkInvoiceExistanceAndAddTransaction(Long userId, Transaction transaction) {

    }

    private Transaction generateUnitInstallment(Transaction transaction, LocalDateTime now, LocalDateTime nextClosingDay
            , BigDecimal pricePerMonth, Long amountTransactions, Long totalInstallment, String uniqueIdentifier) {
        Transaction transactionPerMonth = new Transaction(transaction);

        if (now.isBefore(nextClosingDay) && amountTransactions.equals(1L)) {
            transactionPerMonth.setTransactionDate(nextClosingDay);
        } else {
            nextClosingDay = nextClosingDay.plusMonths(1L);
            transactionPerMonth.setTransactionDate(nextClosingDay);
        }
        transactionPerMonth.setInstallmentNumber(amountTransactions);
        transactionPerMonth.setTotalInstallment(totalInstallment);
        transactionPerMonth.setValueTransaction(pricePerMonth);
        transactionPerMonth.setInstallmentUUID(uniqueIdentifier);

        return transactionPerMonth;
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
        Long categoryId = transaction.getCategory().getId();
        Categories categoryEnum = Categories.findById(categoryId);
        Category category;

        if (categoryEnum == null) {
            category = categoryGateway.findById(transaction.getUser().getId(), transaction.getCategory().getId());

            if (category != null && !category.getActive()) {
                throw new DisabledCategoryException();
            } else if (category == null) {
                throw new CategoryDoesNotExists();
            }
        } else {
            category = new Category(categoryEnum.getId(), null, StringUtils.capitalize(categoryEnum.name()), categoryEnum.getDescriptionUS(), Boolean.TRUE);
        }

        return category;
    }

}
