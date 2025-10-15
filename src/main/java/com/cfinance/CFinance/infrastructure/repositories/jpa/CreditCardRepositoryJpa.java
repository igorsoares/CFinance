package com.cfinance.CFinance.infrastructure.repositories.jpa;

import com.cfinance.CFinance.core.domain.CreditCard;
import com.cfinance.CFinance.infrastructure.persistence.CreditCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CreditCardRepositoryJpa extends JpaRepository<CreditCardEntity, Long> {

    @Query("select cc from CreditCardEntity cc where cc.id = :ccId and cc.user.id = :userId")
    Optional<CreditCardEntity> findByIdAndUser(Long ccId, Long userId);

    @Query("select cc from CreditCardEntity cc where cc.user.id = :userId")
    List<CreditCardEntity> findAllByUserId(Long userId);

    @Query("select cc from CreditCardEntity cc where cc.name = :name and cc.user.id = :id")
    Optional<CreditCardEntity> findByUserIdAndCreditCardName(Long id, String name);
}
