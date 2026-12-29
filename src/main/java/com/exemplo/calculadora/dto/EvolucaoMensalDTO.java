package com.exemplo.calculadora.dto;

import java.math.BigDecimal;

public record EvolucaoMensalDTO(
        Integer mes,
        BigDecimal totalInvestido,
        BigDecimal jurosAcumulados,
        BigDecimal montanteTotal
) {
}
