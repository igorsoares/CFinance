package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.infrastructure.persistence.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepositoryJpa extends JpaRepository<CategoryEntity, Long> {
    @Query("select ct from CategoryEntity ct where ct.userId = :idUser")
    List<CategoryEntity> findAllByUserId(Long idUser);

    @Query("select ct from CategoryEntity ct where ct.userId = :idUser and ct.name = :categoryName")
    Optional<CategoryEntity> findByCategoryNameAndUserId(String categoryName, Long idUser);
}
