package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.creditcards.AddNewCreditCardUseCase;
import com.cfinance.CFinance.infrastructure.utils.GetUserFromSecurityContextHolder;
import com.cfinance.CFinance.presentation.dtos.request.NewCreditCardRequestDTO;
import com.cfinance.CFinance.presentation.mappers.CreditCardPresentationMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/credit-card")
public class CreditCardPresentation {

    private final AddNewCreditCardUseCase addNewCreditCardUseCase;
    private final CreditCardPresentationMapper creditCardPresentationMapper;

    public CreditCardPresentation(AddNewCreditCardUseCase addNewCreditCardUseCase, CreditCardPresentationMapper creditCardPresentationMapper) {
        this.addNewCreditCardUseCase = addNewCreditCardUseCase;
        this.creditCardPresentationMapper = creditCardPresentationMapper;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveNewCreditCard(@RequestBody NewCreditCardRequestDTO newCreditCardRequestDTO) {
        var creditDomain = creditCardPresentationMapper.requestDtoToDomain(newCreditCardRequestDTO);
        creditDomain.setUser(GetUserFromSecurityContextHolder.toUserDomain());
        addNewCreditCardUseCase.execute(creditDomain);
        return ResponseEntity.ok().build();
    }
}
