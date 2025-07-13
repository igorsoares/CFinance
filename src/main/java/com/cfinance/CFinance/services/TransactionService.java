package com.cfinance.CFinance.services;

import com.cfinance.CFinance.dtos.input.TransactionInsertInputDTO;
import com.cfinance.CFinance.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }


    public void insertNewTransaction(TransactionInsertInputDTO transactionInsertInputDTO) {
        verifyFields();

    }

    private void verifyFields(){

    }
}
