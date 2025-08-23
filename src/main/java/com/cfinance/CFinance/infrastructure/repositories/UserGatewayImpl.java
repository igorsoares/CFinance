package com.cfinance.CFinance.infrastructure.repositories;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.gateway.UserGateway;
import com.cfinance.CFinance.infrastructure.mappers.UserMapperInfra;
import com.cfinance.CFinance.infrastructure.persistence.UserEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.UserRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserGatewayImpl implements UserGateway {
    private final UserRepositoryJpa userRepositoryJpa;
    private final UserMapperInfra userMapperInfra;

    public UserGatewayImpl(UserRepositoryJpa userRepositoryJpa, UserMapperInfra userMapperInfra) {
        this.userRepositoryJpa = userRepositoryJpa;
        this.userMapperInfra = userMapperInfra;
    }

    @Override
    public Optional<User> findUserByUsername(String username) {
        return userRepositoryJpa.findByUsername(username).map(userMapperInfra::entityToDomain);
    }

    @Override
    public User save(User user) {
        UserEntity savedEntity = userRepositoryJpa.save(userMapperInfra.domainToEntity(user));
        return userMapperInfra.entityToDomain(savedEntity);
    }
}
