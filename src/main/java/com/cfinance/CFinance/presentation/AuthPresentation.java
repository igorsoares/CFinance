package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.user.AuthenticationUseCase;
import com.cfinance.CFinance.application.usecases.user.CreateCommonUserAccountUseCase;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.views.UserAuthenticated;
import com.cfinance.CFinance.infrastructure.configuration.JwtService;
import com.cfinance.CFinance.presentation.dtos.request.CommonUserRegisterRequestDTO;
import com.cfinance.CFinance.presentation.dtos.request.UserAuthenticationRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthPresentation {

    private final AuthenticationUseCase authenticationUseCase;
    private final CreateCommonUserAccountUseCase createCommonUserAccountUseCase;
    private final JwtService jwtService;

    public AuthPresentation(AuthenticationUseCase authenticationUseCase, CreateCommonUserAccountUseCase createCommonUserAccountUseCase, JwtService jwtService) {
        this.authenticationUseCase = authenticationUseCase;
        this.createCommonUserAccountUseCase = createCommonUserAccountUseCase;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserAuthenticationRequestDTO userAuthenticationRequestDTO) {
        UserAuthenticated userAuthenticated = authenticationUseCase.execute(userAuthenticationRequestDTO.username(), userAuthenticationRequestDTO.password());
        return ResponseEntity.ok().body(userAuthenticated.getToken());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody CommonUserRegisterRequestDTO commonUserRegisterRequestDTO) {
        User createdUser = createCommonUserAccountUseCase.execute(
                new User(commonUserRegisterRequestDTO.username(), commonUserRegisterRequestDTO.password())
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


}
