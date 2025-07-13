package com.cfinance.CFinance.controllers;

import com.cfinance.CFinance.dtos.input.TransactionInsertInputDTO;
import com.cfinance.CFinance.services.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transaction")
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Void> insertNewTransaction(@RequestBody @Valid TransactionInsertInputDTO transactionInsertInputDTO) {
        transactionService.insertNewTransaction(transactionInsertInputDTO);
        return ResponseEntity.ok().build();
    }

}
