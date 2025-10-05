package com.cfinance.CFinance.infrastructure.utils;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.infrastructure.persistence.UserEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class GetUserFromSecurityContextHolder {

    public static User toUserDomain() {
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        UserEntity userEntity = (UserEntity) usernamePasswordAuthenticationToken.getPrincipal();
        return new User(userEntity.getId(), userEntity.getUsername(), userEntity.getPassword(), userEntity.getRole(), userEntity.getCreatedAt());
    }
}
