package com.cfinance.CFinance.application.usecases.category;

import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.exceptions.InvalidUserIdException;
import com.cfinance.CFinance.core.gateway.CategoryGateway;

import java.util.List;

public class ListAllCategoriesByUserUsecase {

    private final CategoryGateway categoryGateway;

    public ListAllCategoriesByUserUsecase(CategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }

    public List<Category> execute(Long idUser) {
        if (idUser < 1) {
            throw new InvalidUserIdException("Invalid user id : " + idUser);
        }
        return categoryGateway.findAllCategoriesByUserId(idUser);
    }


}
