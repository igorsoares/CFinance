package com.cfinance.CFinance.dtos.output;

import lombok.Data;

@Data
public class CategoryOutputDTO {
    private String nome;
    private String tipo;
    private String descricao;
    private Boolean ativo;
}
