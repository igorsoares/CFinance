package com.cfinance.CFinance.core.domain.enums;

import java.util.Arrays;

/**
 * System default categories
 */
public enum Categories {

    ELECTRONICS(1L, "Computers, cell phones, tablets, etc.", "Computadores, celulares, tablets, etc."),
    HEALTH(2L, "Medication, medical appointments, exams", "Medicamentos, consultas, exames"),
    LEISURE(3L, "Cinema, restaurants, travel, entertainment","Cinema, restaurantes, viagens, entretenimento"),
    FOOD(4L, "Supermarket, farmers market, delivery", "Supermercado, feira, delivery" ),
    TRANSPORT(5L, "Fuel, public transportation, ride-hailing apps","Combustível, transporte público, aplicativos"),
    HOUSING(6L, "Rent, condominium fees, household bills", "Aluguel, condomínio, contas da casa"),
    EDUCATION(7L, "Courses, books, school supplies","Cursos, livros, material escolar"),
    CLOTHING(8L, "Clothes, shoes, accessories","Roupas, calçados, acessórios"),
    SERVICES(9L, "Internet, phone, streaming, etc.","Internet, telefone, streaming, etc."),
    OTHER_EXPENSES(10L,"Miscellaneous uncategorized expenses","Gastos diversos não categorizados"),
    SALARY(11L, "Monthly salary","Salário mensal"),
    FREELANCE(12L, "Side jobs and freelance work", "Trabalhos extras e freelances"),
    INVESTMENTS(13L, "Investment income", "Rendimentos de investimentos"),
    SALES(14L, "Sale of products or services", "Vendas de produtos ou serviços"),
    GIFTS(15L, "Money received as a gift","Dinheiro recebido como presente"),
    OTHER_INCOME(16L,"Miscellaneous uncategorized income","Entradas diversas não categorizadas")
    ;

    private Long id;
    private String descriptionUS;
    private String descriptionBR;

    public Long getId() {
        return id;
    }

    public String getDescriptionUS() {
        return descriptionUS;
    }

    public String getDescriptionBR() {
        return descriptionBR;
    }

    public static Categories findById(Long id){
        return Arrays.stream(Categories.values())
                .filter(ct -> ct.id.equals(id))
                .findFirst()
                .orElse(null);
    }

    Categories(Long id, String descriptionUS, String descriptionBR) {
        this.id = id;
        this.descriptionUS = descriptionUS;
        this.descriptionBR = descriptionBR;
    }
}
