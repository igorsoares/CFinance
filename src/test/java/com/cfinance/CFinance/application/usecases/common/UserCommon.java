package com.cfinance.CFinance.application.usecases.common;

import com.cfinance.CFinance.core.domain.User;
import com.cfinance.CFinance.core.domain.enums.UserRole;

public class UserCommon {

    public static User buildDefault(){
        User user = new User();
        user.setId(1L);
        user.setUsername("cfinance.test");
        user.setPassword("password to be changed to BCRYPT LATER"); // TODO remember this
        user.setRole(UserRole.USER);
        return user;
    }

}
