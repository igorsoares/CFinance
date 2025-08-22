package com.cfinance.CFinance.infrastructure.configuration;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.cfinance.CFinance.infrastructure.persistence.UserEntity;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class JwtService implements IJwtService{

    @Value("${api.security.token.secret}")
    private String jwtSecret;

    @Value("${api.name}")
    private String issuer;

    @Override
    public String generateToken(UserEntity userEntity){
        Algorithm hmacAlgo = Algorithm.HMAC256(jwtSecret);
        return JWT.create()
                .withIssuer(issuer)
                .withSubject(userEntity.getUsername())
                .withExpiresAt(
                        LocalDateTime.now()
                                .plusHours(2L)
                                .toInstant(ZoneOffset.UTC)
                )
                .sign(hmacAlgo);
    }

    @Override
    public void verifyJwtToken(String jwtToken){
        Algorithm hmacAlgo = Algorithm.HMAC256(jwtSecret);
        JWT.require(hmacAlgo)
                .withIssuer(issuer)
                .build()
                .verify(jwtToken)
                .getSubject();
    }

}
