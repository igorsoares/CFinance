package com.cfinance.CFinance.application.usecases.category;

import com.cfinance.CFinance.application.usecases.interfaces.IListAllCategoriesByUser;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.CategoryGateway;

import java.util.List;

public class ListAllCategoriesByUserUsecase implements IListAllCategoriesByUser {

    private final CategoryGateway categoryGateway;

    public ListAllCategoriesByUserUsecase(CategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }

    @Override
    public List<Category> execute(User user) {
        return categoryGateway.findAllCategoriesByUserId(user.getId());
    }


}
