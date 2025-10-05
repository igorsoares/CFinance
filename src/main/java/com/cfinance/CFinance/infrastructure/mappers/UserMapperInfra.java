package com.cfinance.CFinance.infrastructure.mappers;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.domain.interfaces.IMapper;
import com.cfinance.CFinance.infrastructure.persistence.UserEntity;
import org.mapstruct.Mapper;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

@Mapper(componentModel = "spring")
public interface UserMapperInfra extends IMapper<UserEntity, User> {
    User usernamePasswordAuthenticationTokenToDomain(UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken);
}
