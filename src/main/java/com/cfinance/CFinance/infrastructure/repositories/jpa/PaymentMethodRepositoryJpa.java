package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.infrastructure.persistence.PaymentMethodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentMethodRepositoryJpa extends JpaRepository<PaymentMethodEntity, Long> {
}
