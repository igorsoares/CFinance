package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.user.AuthenticationUseCase;
import com.cfinance.CFinance.presentation.dtos.request.UserAuthenticationRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthPresentation {

    private final AuthenticationUseCase authenticationUseCase;

    public AuthPresentation(AuthenticationUseCase authenticationUseCase) {
        this.authenticationUseCase = authenticationUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserAuthenticationRequestDTO userAuthenticationRequestDTO){
        authenticationUseCase.execute(userAuthenticationRequestDTO.username(), userAuthenticationRequestDTO.password());

        return ResponseEntity.ok().build();
    }


}
