package com.cfinance.CFinance.infrastructure.configuration;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Component
public class JwtService {

    @Value("${api.security.token.secret}")
    private String jwtSecret;

    @Value("${api.name}")
    private String issuer;

    public String generateToken(String username) {
        Algorithm hmacAlgo = Algorithm.HMAC256(jwtSecret);
        return JWT.create()
                .withIssuer(issuer)
                .withSubject(username)
                .withExpiresAt(
                        LocalDateTime.now()
                                .plusHours(2L)
                                .toInstant(ZoneOffset.UTC)
                )
                .sign(hmacAlgo);
    }

    public void verifyJwtToken(String jwtToken) {
        Algorithm hmacAlgo = Algorithm.HMAC256(jwtSecret);
        JWT.require(hmacAlgo)
                .withIssuer(issuer)
                .build()
                .verify(jwtToken)
                .getSubject();
    }

}
