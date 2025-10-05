package com.cfinance.CFinance.infrastructure.configuration.auth;

import com.cfinance.CFinance.infrastructure.persistence.UserAuthenticated;
import com.cfinance.CFinance.infrastructure.repositories.jpa.UserRepositoryJpa;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService implements UserDetailsService {
    private final UserRepositoryJpa userRepositoryJpa;

    public AuthorizationService(UserRepositoryJpa userRepositoryJpa) {
        this.userRepositoryJpa = userRepositoryJpa;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepositoryJpa.findByUsername(username)
                .map(UserAuthenticated::new)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }
}
