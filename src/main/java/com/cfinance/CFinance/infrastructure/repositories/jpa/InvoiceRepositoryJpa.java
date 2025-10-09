package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.infrastructure.persistence.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepositoryJpa extends JpaRepository<InvoiceEntity, Long> {
}
