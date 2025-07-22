package com.cfinance.CFinance.services;

import com.cfinance.CFinance.models.Category;
import com.cfinance.CFinance.repository.CategoryRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategory() {
        return categoryRepository.findAll();
    }


    private Category getCategoryById(Long id){
        return null;
        //return Optional.of(categoryRepository.findById(id)).orElseThrow();
    }

    public void existsById(@NotNull(message = "Category is required.") Long category) {
    }
}
