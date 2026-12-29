package com.exemplo.calculadora.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record SimulacaoRequest(
        @NotNull @DecimalMin("0.0") BigDecimal capitalInicial,
        @NotNull @DecimalMin("0.0") BigDecimal aporteMensal,
        @NotNull @DecimalMin("0.0") BigDecimal taxaAnualPercentual,
        @NotNull @Min(1) Integer meses
) {
}
