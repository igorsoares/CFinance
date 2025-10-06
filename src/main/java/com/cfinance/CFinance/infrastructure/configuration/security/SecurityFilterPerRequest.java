package com.cfinance.CFinance.infrastructure.configuration.security;

import com.cfinance.CFinance.infrastructure.configuration.auth.JwtService;
import com.cfinance.CFinance.infrastructure.persistence.UserEntity;
import com.cfinance.CFinance.infrastructure.repositories.jpa.UserRepositoryJpa;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class SecurityFilterPerRequest extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepositoryJpa userRepositoryJpa;

    public SecurityFilterPerRequest(JwtService jwtService, UserRepositoryJpa userRepositoryJpa) {
        this.jwtService = jwtService;
        this.userRepositoryJpa = userRepositoryJpa;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = getToken(request);

        if (token != null) {
            String user = this.jwtService.verifyJwtToken(token);
            UserEntity userEntity = userRepositoryJpa.findByUsername(user)
                    .orElseThrow(() -> new RuntimeException("The user from token no longer exists on Database."));
            UsernamePasswordAuthenticationToken userAndPassContainer = new UsernamePasswordAuthenticationToken(
                    userEntity, userEntity.getPassword(), List.of(new SimpleGrantedAuthority("ROLE_" + userEntity.getRole().name())));

            SecurityContextHolder.getContext().setAuthentication(userAndPassContainer);
        }

        filterChain.doFilter(request, response);
    }

    private String getToken(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null) return null;
        return authHeader.replace("Bearer ", "");
    }


}
