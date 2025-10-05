package com.cfinance.CFinance.application.usecases.category;

import com.cfinance.CFinance.application.usecases.interfaces.IListAllCategoriesByUser;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.domain.enums.Categories;
import com.cfinance.CFinance.core.gateway.CategoryGateway;

import java.util.ArrayList;
import java.util.List;

public class ListAllCategoriesByUserUseCase implements IListAllCategoriesByUser {

    private final CategoryGateway categoryGateway;

    public ListAllCategoriesByUserUseCase(CategoryGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }

    @Override
    public List<Category> execute(User user) {
        List<Category> allCategories = new ArrayList<>(categoryGateway.findAllCategoriesByUserId(user.getId()));

        for (Categories categories : Categories.values()) {
            // TODO insert language on token and check here.
            allCategories.add(new Category(categories.getId(), user.getId(), categories.name(), categories.getDescriptionUS(), Boolean.TRUE));
        }

        return allCategories;
    }


}
