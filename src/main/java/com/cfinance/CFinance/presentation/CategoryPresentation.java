package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.category.ListAllCategoriesByUserUsecase;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.presentation.mappers.CategoryPresentationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryPresentation {
    @Autowired
    private ListAllCategoriesByUserUsecase listAllCategoriesByUserUsecase;
    @Autowired
    private CategoryPresentationMapper categoryPresentationMapper;


    @GetMapping("/findAllByUser")
    public ResponseEntity<?> findAllByUser() {
        // TODO by implementing Spring Security it will be possible to get user from context
        List<Category> categoryEntities = listAllCategoriesByUserUsecase.execute(new User(1L));
        if (categoryEntities.isEmpty())
            return ResponseEntity.noContent().build();

        return ResponseEntity.ok().body(categoryEntities.stream().map(categoryPresentationMapper::domainToResponseDto).toList());
    }


}
