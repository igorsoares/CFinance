package com.cfinance.CFinance.controllers;

import com.cfinance.CFinance.services.TransacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transacao")
public class TransacaoController {
    private final TransacaoService transacaoService;

}
