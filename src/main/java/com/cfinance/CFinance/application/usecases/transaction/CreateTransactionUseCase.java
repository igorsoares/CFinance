package com.cfinance.CFinance.application.usecases.transaction;

import com.cfinance.CFinance.application.usecases.interfaces.ICreateTransaction;
import com.cfinance.CFinance.core.domain.*;
import com.cfinance.CFinance.core.domain.enums.Categories;
import com.cfinance.CFinance.core.domain.interfaces.TransactionUniqueIdentifier;
import com.cfinance.CFinance.core.exceptions.InvalidPaymentMethod;
import com.cfinance.CFinance.core.exceptions.category.CategoryDoesNotExists;
import com.cfinance.CFinance.core.exceptions.category.DisabledCategoryException;
import com.cfinance.CFinance.core.exceptions.creditcard.InvalidCreditCardOwner;
import com.cfinance.CFinance.core.exceptions.creditcard.UnavailableLimit;
import com.cfinance.CFinance.core.gateway.*;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class CreateTransactionUseCase implements ICreateTransaction {
    private final TransactionGateway transactionGateway;
    private final InvoiceGateway invoiceGateway;
    private final CategoryGateway categoryGateway;
    private final PaymentMethodGateway paymentMethodGateway;
    private final CreditCardGateway creditCardGateway;
    private final TransactionUniqueIdentifier transactionUniqueIdentifier;

    private static final int SCALE = 2;

    public CreateTransactionUseCase(TransactionGateway transactionGateway, InvoiceGateway invoiceGateway, CategoryGateway categoryGateway
            , PaymentMethodGateway paymentMethodGateway, CreditCardGateway creditCardGateway, TransactionUniqueIdentifier transactionUniqueIdentifier) {
        this.transactionGateway = transactionGateway;
        this.invoiceGateway = invoiceGateway;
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
        CreditCard creditCard = creditCardGateway.findByIdAndUser(transaction.getCreditCard().getId(), transaction.getUser().getId());

        if (creditCard == null) {
            throw new InvalidCreditCardOwner();
        }

        transaction.setCreditCard(creditCard);

        LocalDateTime nextClosingDay = creditCard.getClosingDay();

        BigDecimal newCreditCardAvailableLimit = creditCard.getAvailableLimit().subtract(transaction.getValueTransaction());

        Boolean creditCardUnavailableLimit = creditCard.getAvailableLimit().compareTo(BigDecimal.ZERO) <= 0;

        Boolean checkNewCreditCardLimitOfNewTransaction = newCreditCardAvailableLimit.compareTo(BigDecimal.ZERO) <= 0;

        if (creditCardUnavailableLimit || checkNewCreditCardLimitOfNewTransaction) {
            throw new UnavailableLimit("You have no limit available.");
        }

        // TODO every time that a invoice is paid, it should sum at the available limit.
        creditCard.setAvailableLimit(newCreditCardAvailableLimit);

        List<Transaction> newInstallmentsTransactions = createAllInstallments(transaction, now, nextClosingDay, pricePerMonth(transaction));

        transactionGateway.saveAll(newInstallmentsTransactions);
        creditCardGateway.saveCreditCard(creditCard);
    }

    private HashMap<Long, BigDecimal> pricePerMonth(Transaction transaction) {
        HashMap<Long, BigDecimal> pricePerMonthToReturn = new HashMap<>();
        BigDecimal transactionFullPrice = transaction.getValueTransaction();
        if (transaction.getTotalInstallment().equals(1L)) {
            pricePerMonthToReturn.put(1L, BigDecimal.valueOf(transaction.getValueTransaction().longValue()));
        } else {
            BigDecimal priceEveryMonth = transactionFullPrice.divide(BigDecimal.valueOf(transaction.getTotalInstallment()), SCALE, RoundingMode.HALF_UP);

            for (long month = 1L; month <= transaction.getTotalInstallment() - 1; month++) {
                pricePerMonthToReturn.put(month, priceEveryMonth);
            }

            BigDecimal priceLastMonth = transactionFullPrice.subtract(
                    priceEveryMonth.multiply(BigDecimal.valueOf(transaction.getTotalInstallment() - 1)) // This will guarantee that infinite decimal is going to work
            );

            pricePerMonthToReturn.put(transaction.getTotalInstallment(), priceLastMonth);
        }

        return pricePerMonthToReturn;
    }


    private List<Transaction> createAllInstallments(Transaction transaction, LocalDateTime now, LocalDateTime nextClosingDay, HashMap<Long, BigDecimal> pricePerMonth) {
        String uniqueIdentifier = transactionUniqueIdentifier.generate();
        List<Transaction> allInstallments = new ArrayList<>();

        nextClosingDay = now.isBefore(nextClosingDay) ? nextClosingDay : nextClosingDay.plusMonths(1L);
        for (var byMonth : pricePerMonth.entrySet()) {
            Transaction transactionByMonth = new Transaction(transaction);
            transactionByMonth.setValueTransaction(byMonth.getValue());
            transactionByMonth.setInstallmentNumber(byMonth.getKey());
            transactionByMonth.setInstallmentUUID(uniqueIdentifier);
            transactionByMonth.setTransactionDate(nextClosingDay);

            checkInvoiceExistanceAndAddTransaction(transactionByMonth);

            allInstallments.add(transactionByMonth);
            nextClosingDay = nextClosingDay.plusMonths(1L);
        }

        return allInstallments;
    }


    private void checkInvoiceExistanceAndAddTransaction(Transaction transaction) {
        Optional<Invoice> invoiceOptional = this.invoiceGateway.findInvoiceByUserIdAndCreditCardAndClosingDate(transaction.getUser().getId(), transaction.getCreditCard().getId(), transaction.getTransactionDate());

        CreditCard creditCard = transaction.getCreditCard();

        if (invoiceOptional.isPresent()) {
            transaction.setInvoice(invoiceOptional.get());
        } else {
            Invoice newInvoice = new Invoice();
            newInvoice.setUser(transaction.getUser());
            newInvoice.setCreditCard(creditCard);
            newInvoice.setClosingDay(transaction.getTransactionDate());
            newInvoice.setDueDay(transaction.getTransactionDate().plusDays(10L)); // TODO decide what will be the logic behind due day
            newInvoice.setPaid(Boolean.FALSE);
            transaction.setInvoice(this.invoiceGateway.save(newInvoice));
        }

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
