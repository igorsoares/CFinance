package com.cfinance.CFinance.core.domain;

import java.time.LocalDateTime;

public class Category {
    private Long id;
    private Long userId; // TODO arrumar idUser (ou userId , definir qual o correto)
    private String name;
    private String description;
    private Boolean active;
    private LocalDateTime createdAt;

    public Category(Long id, Long userId, String name, String description, Boolean active) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.active = active;
    }

    public Category(Long id) {
        this.id = id;
    }

    public Category() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
