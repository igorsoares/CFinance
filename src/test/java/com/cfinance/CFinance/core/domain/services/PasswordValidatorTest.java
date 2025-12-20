package com.cfinance.CFinance.core.domain.services;

import com.cfinance.CFinance.core.exceptions.user.WeakPasswordException;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class PasswordValidatorTest {

    @InjectMocks
    private PasswordValidator passwordValidator;

    @Test
    @DisplayName("It should validate the given password successfully")
    void validatePassword_shouldValidateSuccessfully() {
        String password = "Str0ngP@ssw0rd";

        Boolean validate = passwordValidator.validatePassword(password);

        Assertions.assertThat(validate).isEqualTo(Boolean.TRUE);
    }

    @Test
    @DisplayName("Validate password. Should throw WeakPasswordException with 'empty password' message ")
    void validatePassword_shouldThrowWeakPasswordExceptionWithEmptyPasswordMessage() {
        String password = "";

        Assertions.assertThatThrownBy(() -> passwordValidator.validatePassword(password))
                .isInstanceOf(WeakPasswordException.class)
                .hasMessage("Empty password");
    }

    @Test
    @DisplayName("Validate password. Should throw WeakPasswordException due to minimum password size required ")
    void validatePassword_shouldThrowWeakPasswordExceptionWithDueToRequiredMinimumSize() {
        String password = "weak";

        Assertions.assertThatThrownBy(() -> passwordValidator.validatePassword(password))
                .isInstanceOf(WeakPasswordException.class)
                .hasMessageMatching("Password must be at least 8 characters long");
    }

    @Test
    @DisplayName("Validate password. Should throw WeakPasswordException because it must contains at least one number")
    void validatePassword_shouldThrowWeakPasswordExceptionBecauseItMustContainsAtLeastOneNumber() {
        String password = "StrongPassword";

        Assertions.assertThatThrownBy(() -> passwordValidator.validatePassword(password))
                .isInstanceOf(WeakPasswordException.class)
                .hasMessageMatching("Password must contain at least one number");
    }

    @Test
    @DisplayName("Validate password. Should throw WeakPasswordException because it must contains at least one uppercase letter")
    void validatePassword_shouldThrowWeakPasswordExceptionBecauseItMustContainsAtLeastOneUppercaseLetter() {
        String password = "strongpassw0rd";

        Assertions.assertThatThrownBy(() -> passwordValidator.validatePassword(password))
                .isInstanceOf(WeakPasswordException.class)
                .hasMessageMatching("Password must contain at least one uppercase letter");
    }
}