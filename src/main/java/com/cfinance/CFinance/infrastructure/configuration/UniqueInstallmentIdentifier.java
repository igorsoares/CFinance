package com.cfinance.CFinance.infrastructure.configuration;

import com.cfinance.CFinance.core.domain.interfaces.TransactionUniqueIdentifier;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UniqueInstallmentIdentifier implements TransactionUniqueIdentifier {
    @Override
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
