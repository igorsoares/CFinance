package com.cfinance.CFinance.services;

import com.cfinance.CFinance.dtos.input.TransactionInsertInputDTO;
import com.cfinance.CFinance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    private CategoryService categoryService;

    public void insertNewTransaction(TransactionInsertInputDTO transactionInsertInputDTO) {
        verifyFields(transactionInsertInputDTO);

    }

    private void verifyFields(TransactionInsertInputDTO transactionInsertInputDTO) {
        categoryService.existsById(transactionInsertInputDTO.category());
    }
}
