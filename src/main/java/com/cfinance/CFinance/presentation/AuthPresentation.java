package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.user.AuthenticationUseCase;
import com.cfinance.CFinance.application.usecases.user.CreateCommonUserAccountUseCase;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.views.UserAuthenticated;
import com.cfinance.CFinance.presentation.dtos.request.CommonUserRegisterRequestDTO;
import com.cfinance.CFinance.presentation.dtos.request.UserAuthenticationRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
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

    public AuthPresentation(AuthenticationUseCase authenticationUseCase, CreateCommonUserAccountUseCase createCommonUserAccountUseCase) {
        this.authenticationUseCase = authenticationUseCase;
        this.createCommonUserAccountUseCase = createCommonUserAccountUseCase;
    }

    @Operation(
            summary = "Login endpoint (username and password)",
            description = "Login endpoint (username and password) which returns a JWT token"
    )
    @PostMapping("/login")
    public ResponseEntity<UserAuthenticated> login(@RequestBody UserAuthenticationRequestDTO userAuthenticationRequestDTO) {
        UserAuthenticated userAuthenticated = authenticationUseCase.execute(userAuthenticationRequestDTO.username(), userAuthenticationRequestDTO.password());

        return ResponseEntity.ok().body(userAuthenticated);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody CommonUserRegisterRequestDTO commonUserRegisterRequestDTO) {
        createCommonUserAccountUseCase.execute(
                new User(commonUserRegisterRequestDTO.username(), commonUserRegisterRequestDTO.password())
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


}
