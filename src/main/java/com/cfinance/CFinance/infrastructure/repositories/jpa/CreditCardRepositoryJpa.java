package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.infrastructure.persistence.CreditCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CreditCardRepositoryJpa extends JpaRepository<CreditCardEntity, Long> {
}
