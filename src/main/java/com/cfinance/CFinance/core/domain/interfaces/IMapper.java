package com.cfinance.CFinance.core.domain.interfaces;

public interface IMapper<E,D> {
    D entityToDomain(E entity);
    E domainToEntity(D domain);
}
