package com.exemplo.calculadora.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.exemplo.calculadora.dto.EvolucaoMensalDTO;
import com.exemplo.calculadora.dto.SimulacaoRequest;
import com.exemplo.calculadora.dto.SimulacaoResponse;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CalculadoraServiceTest {

    private final CalculadoraService service = new CalculadoraService();

    @Test
    void deveCalcularComTaxaZeroApenasSomandoAportes() {
        SimulacaoRequest request = new SimulacaoRequest(
                new BigDecimal("1000.00"),
                new BigDecimal("500.00"),
                BigDecimal.ZERO,
                3
        );

        SimulacaoResponse response = service.simular(request);

        assertThat(response.totalInvestido()).isEqualByComparingTo("2500.00");
        assertThat(response.totalJuros()).isEqualByComparingTo("0.00");
        assertThat(response.montanteFinal()).isEqualByComparingTo("2500.00");
        assertThat(response.evolucaoMensal()).hasSize(3);
        assertThat(response.evolucaoMensal().get(2))
                .isEqualTo(new EvolucaoMensalDTO(3, new BigDecimal("2500.00"),
                        new BigDecimal("0.00"), new BigDecimal("2500.00")));
    }

    @Test
    void deveCalcularSemAportesMensais() {
        SimulacaoRequest request = new SimulacaoRequest(
                new BigDecimal("1000.00"),
                BigDecimal.ZERO,
                new BigDecimal("12.0"),
                12
        );

        SimulacaoResponse response = service.simular(request);

        assertThat(response.totalInvestido()).isEqualByComparingTo("1000.00");
        assertThat(response.montanteFinal()).isEqualByComparingTo("1120.00");
        assertThat(response.totalJuros()).isEqualByComparingTo("120.00");
    }

    @Test
    void deveCalcularExemploDoContrato() {
        SimulacaoRequest request = new SimulacaoRequest(
                new BigDecimal("1000.00"),
                new BigDecimal("500.00"),
                new BigDecimal("12.0"),
                60
        );

        SimulacaoResponse response = service.simular(request);

        assertThat(response.totalInvestido()).isEqualByComparingTo("31000.00");
        assertThat(response.montanteFinal()).isEqualByComparingTo("41932.98");
        assertThat(response.totalJuros()).isEqualByComparingTo("10932.98");
        assertThat(response.evolucaoMensal()).hasSize(60);
        assertThat(response.evolucaoMensal().get(0))
                .isEqualTo(new EvolucaoMensalDTO(1, new BigDecimal("1500.00"),
                        new BigDecimal("9.49"), new BigDecimal("1509.49")));
        assertThat(response.evolucaoMensal().get(59))
                .isEqualTo(new EvolucaoMensalDTO(60, new BigDecimal("31000.00"),
                        new BigDecimal("10932.98"), new BigDecimal("41932.98")));
    }
}
