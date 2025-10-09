package com.cfinance.CFinance.infrastructure.persistence;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Table(name = "invoice")
@Entity
public class InvoiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cdId;

    @ManyToOne
    @JoinColumn(name = "id_user")
    private UserEntity userEntity;

    @ManyToOne
    @JoinColumn(name = "credit_card_id")
    private CreditCardEntity creditCardEntity;

    @Column(name = "closing_day")
    private LocalDateTime closingDay;

    @Column(name = "paid")
    private Boolean paid;

    @Column(name = "due_day")
    private LocalDateTime dueDay;

    @Column(name = "dt_created")
    @CreationTimestamp
    private LocalDateTime dtCreated;

    @Column(name = "dt_updated")
    @UpdateTimestamp
    private LocalDateTime dtUpdated;
}
