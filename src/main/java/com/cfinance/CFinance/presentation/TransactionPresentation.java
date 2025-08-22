package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.transaction.CreateTransactionUseCase;
import com.cfinance.CFinance.application.usecases.transaction.CurrentMonthTransactionSummaryUseCase;
import com.cfinance.CFinance.application.usecases.transaction.GetCurrentMonthTransactionsUseCase;
import com.cfinance.CFinance.application.usecases.transaction.NetBalanceByMonthAndYearUseCase;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.presentation.dtos.request.TransactionInsertRequestDTO;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import com.cfinance.CFinance.presentation.dtos.response.TransactionResponseDTO;
import com.cfinance.CFinance.presentation.mappers.TransactionPresentationMapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transaction")
public class TransactionPresentation {
    @Autowired
    private CreateTransactionUseCase createTransactionUseCase;

    @Autowired
    private CurrentMonthTransactionSummaryUseCase currentMonthTransactionSummaryUseCase;

    @Autowired
    private NetBalanceByMonthAndYearUseCase netBalanceByMonthAndYearUseCase;

    @Autowired
    private GetCurrentMonthTransactionsUseCase getCurrentMonthTransactionsUseCase;

    @Autowired
    private TransactionPresentationMapper transactionPresentationMapper;

    @PostMapping
    public ResponseEntity<Void> saveNewTransaction(
            @RequestBody @Valid TransactionInsertRequestDTO transactionInsertRequestDTO
    ) {
        Transaction transactionDomain = transactionPresentationMapper.transactionInsertRequestDTOToTransactionEntity(transactionInsertRequestDTO);

        // TODO to REMOVE when implement Spring Security
        transactionDomain.setUser(new User(1L));

        createTransactionUseCase.execute(transactionDomain);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> findAllTransactionsCurrentMonth() {
        List<Transaction> transactions = getCurrentMonthTransactionsUseCase.execute(null);
        if (transactions.isEmpty()) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        return ResponseEntity.ok(transactions.stream().map(transactionPresentationMapper::transactionEntityToTransactionResponseDto).toList());
    }

    @GetMapping("/current-month-net-balance")
    public ResponseEntity<CurrentMonthNetBalanceResponseDTO> getCurrentMonthNetBalance() {
        // TODO by implementing Spring Security it will be possible to get user from context
        CurrentMonthNetBalanceResponseDTO responseDTO = null;
        Optional<NetMonthBalance> currentMonthNetBalance = Optional.ofNullable(currentMonthTransactionSummaryUseCase.execute(new User(1L)));
        if (currentMonthNetBalance.isPresent()) {
            responseDTO = transactionPresentationMapper.currentMonthNetBalanceToResponse(currentMonthNetBalance.get());
        }
        return ResponseEntity.ok().body(responseDTO);
    }

    @GetMapping("/net-balance/{month}/{year}")
    public ResponseEntity<CurrentMonthNetBalanceResponseDTO> getMonthBalanceByParameters(@PathVariable("month") @Min(value = 1, message = "Month value must be at least 1") @Max(value = 12, message = "Month value bust be at maximum 12") Long month,
                                                                                         @PathVariable("year") Long year) {
        // TODO by implementing Spring Security it will be possible to get user from context
        NetMonthBalance netBalanceResponse = netBalanceByMonthAndYearUseCase.execute(new User(1L), month, year);
        if (netBalanceResponse != null) {
            return ResponseEntity.ok().body(transactionPresentationMapper.currentMonthNetBalanceToResponse(netBalanceResponse));
        }
        return ResponseEntity.noContent().build();
    }


}
