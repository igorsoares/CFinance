package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.transaction.CreateTransactionUseCase;
import com.cfinance.CFinance.application.usecases.transaction.CurrentMonthTransactionSummaryUseCase;
import com.cfinance.CFinance.application.usecases.transaction.GetCurrentMonthTransactionsUseCase;
import com.cfinance.CFinance.application.usecases.transaction.NetBalanceByMonthAndYearUseCase;
import com.cfinance.CFinance.core.domain.Transaction;
import com.cfinance.CFinance.core.views.NetMonthBalance;
import com.cfinance.CFinance.infrastructure.utils.GetUserFromSecurityContextHolder;
import com.cfinance.CFinance.presentation.dtos.request.TransactionInsertRequestDTO;
import com.cfinance.CFinance.presentation.dtos.response.CurrentMonthNetBalanceResponseDTO;
import com.cfinance.CFinance.presentation.dtos.response.TransactionResponseDTO;
import com.cfinance.CFinance.presentation.mappers.TransactionPresentationMapper;
import jakarta.transaction.Transactional;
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
    private final CreateTransactionUseCase createTransactionUseCase;
    private final CurrentMonthTransactionSummaryUseCase currentMonthTransactionSummaryUseCase;
    private final NetBalanceByMonthAndYearUseCase netBalanceByMonthAndYearUseCase;
    private final GetCurrentMonthTransactionsUseCase getCurrentMonthTransactionsUseCase;
    private final TransactionPresentationMapper transactionPresentationMapper;

    public TransactionPresentation(CreateTransactionUseCase createTransactionUseCase, CurrentMonthTransactionSummaryUseCase currentMonthTransactionSummaryUseCase, NetBalanceByMonthAndYearUseCase netBalanceByMonthAndYearUseCase, GetCurrentMonthTransactionsUseCase getCurrentMonthTransactionsUseCase, TransactionPresentationMapper transactionPresentationMapper) {
        this.createTransactionUseCase = createTransactionUseCase;
        this.currentMonthTransactionSummaryUseCase = currentMonthTransactionSummaryUseCase;
        this.netBalanceByMonthAndYearUseCase = netBalanceByMonthAndYearUseCase;
        this.getCurrentMonthTransactionsUseCase = getCurrentMonthTransactionsUseCase;
        this.transactionPresentationMapper = transactionPresentationMapper;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<Void> saveNewTransaction(
            @RequestBody @Valid TransactionInsertRequestDTO transactionInsertRequestDTO
    ) {
        Transaction transactionDomain = transactionPresentationMapper.transactionInsertRequestDTOToTransactionEntity(transactionInsertRequestDTO);
        transactionDomain.setUser(GetUserFromSecurityContextHolder.toUserDomain());

        createTransactionUseCase.execute(transactionDomain);

        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> findAllTransactionsCurrentMonth() {
        List<Transaction> transactions = getCurrentMonthTransactionsUseCase.execute(GetUserFromSecurityContextHolder.toUserDomain());
        if (transactions.isEmpty()) {
            return ResponseEntity.ok(new ArrayList<>());
        }
        return ResponseEntity.ok(transactions.stream().map(transactionPresentationMapper::transactionEntityToTransactionResponseDto).toList());
    }

    @GetMapping("/current-month-net-balance")
    public ResponseEntity<CurrentMonthNetBalanceResponseDTO> getCurrentMonthNetBalance() {
        CurrentMonthNetBalanceResponseDTO responseDTO = null;
        Optional<NetMonthBalance> currentMonthNetBalance = Optional.ofNullable(currentMonthTransactionSummaryUseCase.execute(GetUserFromSecurityContextHolder.toUserDomain()));
        if (currentMonthNetBalance.isPresent()) {
            responseDTO = transactionPresentationMapper.currentMonthNetBalanceToResponse(currentMonthNetBalance.get());
        }
        return ResponseEntity.ok().body(responseDTO);
    }

    @GetMapping("/net-balance/{month}/{year}")
    public ResponseEntity<CurrentMonthNetBalanceResponseDTO> getMonthBalanceByParameters(@PathVariable("month") @Min(value = 1, message = "Month value must be at least 1") @Max(value = 12, message = "Month value bust be at maximum 12") Long month,
                                                                                         @PathVariable("year") Long year) {
        NetMonthBalance netBalanceResponse = netBalanceByMonthAndYearUseCase.execute(GetUserFromSecurityContextHolder.toUserDomain(), month, year);
        if (netBalanceResponse != null) {
            return ResponseEntity.ok().body(transactionPresentationMapper.currentMonthNetBalanceToResponse(netBalanceResponse));
        }
        return ResponseEntity.noContent().build();
    }


}
