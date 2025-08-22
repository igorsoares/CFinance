package com.cfinance.CFinance.presentation;

import com.cfinance.CFinance.application.usecases.paymentmethod.ListAllPaymentMethodsUseCase;
import com.cfinance.CFinance.presentation.dtos.response.PaymentMethodResponseDto;
import com.cfinance.CFinance.presentation.mappers.PaymentMethodPresentationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payment-method")
public class PaymentMethodPresentation {

    @Autowired
    private ListAllPaymentMethodsUseCase listAllPaymentMethodsUseCase;
    @Autowired
    private PaymentMethodPresentationMapper paymentMethodPresentationMapperPresentation;

    @GetMapping
    public ResponseEntity<List<PaymentMethodResponseDto>> findAllPaymentMethod() {
        return ResponseEntity.ok(
                listAllPaymentMethodsUseCase.execute()
                .stream()
                .map(paymentMethodPresentationMapperPresentation::domainToResponseDto)
                .toList());
    }

}
