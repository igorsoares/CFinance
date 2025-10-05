package com.cfinance.CFinance.application.usecases.category;

import com.cfinance.CFinance.application.usecases.interfaces.ICreateCategory;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.exceptions.category.*;
import com.cfinance.CFinance.core.exceptions.user.UsernameDoesntExistsException;
import com.cfinance.CFinance.core.gateway.CategoryGateway;
import com.cfinance.CFinance.core.gateway.UserGateway;

import java.util.Objects;

public class CreateCategoryUseCase implements ICreateCategory {
    private final CategoryGateway categoryGateway;
    private final UserGateway userGateway;

    public CreateCategoryUseCase(CategoryGateway categoryGateway, UserGateway userGateway) {
        this.categoryGateway = categoryGateway;
        this.userGateway = userGateway;
    }

    @Override
    public void execute(User user, Category category) {
        if (category == null) {
            throw new CategoryNullException();
        }

        if (category.getName() == null || category.getName().isEmpty()) {
            throw new InvalidCategoryNameException();
        }

        if (category.getDescription() == null || category.getDescription().isEmpty()) {
            throw new InvalidCategoryDescriptionException();
        }

        User userFromGateway = userGateway.findUserByUsername(user.getUsername()).orElseThrow(UsernameDoesntExistsException::new);

        if(!Objects.equals(userFromGateway.getId(), category.getUserId())){
            throw new UserCategoryDoesntMatch();
        }

        this.categoryGateway.findCategoryByNameAndUser(category.getName(), user.getId()).ifPresent(x -> {
            throw new CategoryNameAlreadyExistsException();
        });


        category.setUserId(user.getId());

        this.categoryGateway.saveCategory(category);
    }
}
