package com.cfinance.CFinance.application.usecases.user;

import com.cfinance.CFinance.application.usecases.interfaces.ICreateUser;
import com.cfinance.CFinance.application.usecases.interfaces.IPasswordEncrypter;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.domain.enums.UserRole;
import com.cfinance.CFinance.core.domain.interfaces.IPasswordValidation;
import com.cfinance.CFinance.core.exceptions.user.InvalidUserRoleCreation;
import com.cfinance.CFinance.core.exceptions.user.UsernameAlreadyExists;
import com.cfinance.CFinance.core.gateway.UserGateway;

import java.time.LocalDateTime;

/**
 * A use case for user creation.
 * <p>This use case is for <strong>USER ROLE</strong> only.
 *
 * @author Igor
 */
public class CreateCommonUserAccountUseCase implements ICreateUser {
    private final UserGateway userGateway;
    private final IPasswordEncrypter encrypter;
    private final IPasswordValidation IPasswordValidation;

    public CreateCommonUserAccountUseCase(UserGateway userGateway, IPasswordEncrypter passwordEncrypter, IPasswordValidation IPasswordValidation) {
        this.userGateway = userGateway;
        this.encrypter = passwordEncrypter;
        this.IPasswordValidation = IPasswordValidation;
    }


    @Override
    public User execute(User user) {
        this.IPasswordValidation.validatePassword(user.getPassword());

        if (this.userGateway.findUserByUsername(user.getUsername()).isPresent()) {
            throw new UsernameAlreadyExists();
        }

        if (user.getRole() != null && user.getRole().equals(UserRole.ADMIN)) {
            throw new InvalidUserRoleCreation("Unauthorized role for user creation : " + UserRole.ADMIN.name());
        }
        user.setRole(UserRole.USER);
        user.setPassword(encrypter.encrypt(user.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        return this.userGateway.save(user);
    }


}
