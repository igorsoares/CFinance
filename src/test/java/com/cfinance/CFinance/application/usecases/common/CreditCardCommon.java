package com.cfinance.CFinance.application.usecases.common;

import com.cfinance.CFinance.core.domain.CreditCard;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreditCardCommon {
    public static CreditCard buildDefault(){
        LocalDateTime dueDate = LocalDateTime.now().plusDays(5L);

//        CreditCard cc = new CreditCard(1L, null, "Test", "Credit card test", BigDecimal.valueOf(1000L), BigDecimal.valueOf(1000L), BigDecimal.ZERO,  );

        return null;
    }

}
