package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.creditcards.AddNewCreditCardUseCase;
import com.cfinance.CFinance.application.usecases.creditcards.AllUserCreditCardsUseCase;
import com.cfinance.CFinance.infrastructure.utils.GetUserFromSecurityContextHolder;
import com.cfinance.CFinance.presentation.dtos.request.NewCreditCardRequestDTO;
import com.cfinance.CFinance.presentation.mappers.CreditCardPresentationMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/credit-card")
public class CreditCardPresentation {

    private final AddNewCreditCardUseCase addNewCreditCardUseCase;
    private final CreditCardPresentationMapper creditCardPresentationMapper;
    private final AllUserCreditCardsUseCase allUserCreditCardsUseCase;

    public CreditCardPresentation(AddNewCreditCardUseCase addNewCreditCardUseCase, CreditCardPresentationMapper creditCardPresentationMapper
            , AllUserCreditCardsUseCase allUserCreditCardsUseCase) {
        this.addNewCreditCardUseCase = addNewCreditCardUseCase;
        this.creditCardPresentationMapper = creditCardPresentationMapper;
        this.allUserCreditCardsUseCase = allUserCreditCardsUseCase;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveNewCreditCard(@RequestBody NewCreditCardRequestDTO newCreditCardRequestDTO) {
        var creditDomain = creditCardPresentationMapper.requestDtoToDomain(newCreditCardRequestDTO);
        creditDomain.setUser(GetUserFromSecurityContextHolder.toUserDomain());
        addNewCreditCardUseCase.execute(creditDomain);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/find/all-by-user")
    public ResponseEntity<?> findAllCCByUser() {
        return ResponseEntity.ok(this.allUserCreditCardsUseCase.execute(GetUserFromSecurityContextHolder.toUserDomain()));
    }
}
