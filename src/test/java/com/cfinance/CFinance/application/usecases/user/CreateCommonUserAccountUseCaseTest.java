package com.cfinance.CFinance.application.usecases.user;

import com.cfinance.CFinance.core.domain.interfaces.IPasswordValidation;
import com.cfinance.CFinance.core.domain.services.PasswordValidator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CreateCommonUserAccountUseCaseTest {
    @InjectMocks
    private CreateCommonUserAccountUseCase createCommonUserAccountUseCase;

    @Mock
    private IPasswordValidation passwordValidation;

    @BeforeEach
    void setup(){
        this.passwordValidation = new PasswordValidator();
    }

    @Test
    void execute() {
        this.passwordValidation.validatePassword("teste");
        Assertions.assertThat(1).isEqualTo(1);
    }
}