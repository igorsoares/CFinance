package com.cfinance.CFinance.core.gateway;

import com.cfinance.CFinance.core.domain.User;

import java.util.Optional;

public interface UserGateway {
    Optional<User> findUserByUsername(String username);
    User save(User user);
}
