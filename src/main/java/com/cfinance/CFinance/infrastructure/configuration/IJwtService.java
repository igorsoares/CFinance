package com.cfinance.CFinance.infrastructure.configuration;

import com.cfinance.CFinance.infrastructure.persistence.UserEntity;

public interface IJwtService {
    String generateToken(UserEntity userEntity);
    void verifyJwtToken(String token);
}
