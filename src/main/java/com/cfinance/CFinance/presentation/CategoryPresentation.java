package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.category.CreateCategoryUseCase;
import com.cfinance.CFinance.application.usecases.category.ListAllCategoriesByUserUseCase;
import com.cfinance.CFinance.core.domain.Category;
import com.cfinance.CFinance.infrastructure.utils.GetUserFromSecurityContextHolder;
import com.cfinance.CFinance.presentation.dtos.request.NewCategoryRequest;
import com.cfinance.CFinance.presentation.dtos.response.CategoryResponseDTO;
import com.cfinance.CFinance.presentation.mappers.CategoryPresentationMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryPresentation {

    private final ListAllCategoriesByUserUseCase listAllCategoriesByUserUsecase;
    private final CreateCategoryUseCase createCategoryUseCase;
    private final CategoryPresentationMapper categoryPresentationMapper;

    public CategoryPresentation(ListAllCategoriesByUserUseCase listAllCategoriesByUserUsecase, CreateCategoryUseCase createCategoryUseCase, CategoryPresentationMapper categoryPresentationMapper) {
        this.listAllCategoriesByUserUsecase = listAllCategoriesByUserUsecase;
        this.createCategoryUseCase = createCategoryUseCase;
        this.categoryPresentationMapper = categoryPresentationMapper;
    }

    @GetMapping("/findAllByUser")
    public ResponseEntity<List<CategoryResponseDTO>> findAllByUser() {
        List<Category> categoryEntities = listAllCategoriesByUserUsecase.execute(GetUserFromSecurityContextHolder.toUserDomain());
        if (categoryEntities.isEmpty())
            return ResponseEntity.noContent().build();

        return ResponseEntity.ok().body(categoryEntities.stream().map(categoryPresentationMapper::domainToResponseDto).toList());
    }

    @PostMapping
    public ResponseEntity<Void> saveNewCategory(@RequestBody NewCategoryRequest newCategoryRequest) {
        createCategoryUseCase.execute(GetUserFromSecurityContextHolder.toUserDomain(), categoryPresentationMapper.newCategoryRequestToDomain(newCategoryRequest));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


}
