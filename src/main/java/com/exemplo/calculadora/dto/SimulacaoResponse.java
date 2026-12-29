package com.exemplo.calculadora.dto;

import java.math.BigDecimal;
import java.util.List;

public record SimulacaoResponse(
        BigDecimal totalInvestido,
        BigDecimal totalJuros,
        BigDecimal montanteFinal,
        List<EvolucaoMensalDTO> evolucaoMensal
) {
}
