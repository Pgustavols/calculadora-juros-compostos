package com.exemplo.calculadora.service;

import com.exemplo.calculadora.dto.EvolucaoMensalDTO;
import com.exemplo.calculadora.dto.SimulacaoRequest;
import com.exemplo.calculadora.dto.SimulacaoResponse;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

    private static final MathContext MC = MathContext.DECIMAL128;
    private static final int ESCALA_MONETARIA = 2;
    private static final BigDecimal CEM = BigDecimal.valueOf(100);
    private static final BigDecimal DOZE = BigDecimal.valueOf(12);

    public SimulacaoResponse simular(SimulacaoRequest request) {
        BigDecimal capitalInicial = request.capitalInicial();
        BigDecimal aporteMensal = request.aporteMensal();
        BigDecimal taxaMensal = converterTaxaAnualParaMensal(request.taxaAnualPercentual());
        int meses = request.meses();

        BigDecimal saldo = capitalInicial;
        BigDecimal totalInvestido = capitalInicial;
        List<EvolucaoMensalDTO> evolucaoMensal = new ArrayList<>(meses);

        for (int mes = 1; mes <= meses; mes++) {
            BigDecimal juros = saldo.multiply(taxaMensal, MC);
            saldo = saldo.add(juros, MC);

            saldo = saldo.add(aporteMensal, MC);
            totalInvestido = totalInvestido.add(aporteMensal, MC);

            BigDecimal jurosAcumulados = saldo.subtract(totalInvestido, MC);

            evolucaoMensal.add(new EvolucaoMensalDTO(
                    mes,
                    arredondar(totalInvestido),
                    arredondar(jurosAcumulados),
                    arredondar(saldo)
            ));
        }

        BigDecimal totalInvestidoFinal = arredondar(totalInvestido);
        BigDecimal montanteFinal = arredondar(saldo);
        BigDecimal totalJuros = montanteFinal.subtract(totalInvestidoFinal);

        return new SimulacaoResponse(
                totalInvestidoFinal,
                totalJuros,
                montanteFinal,
                evolucaoMensal
        );
    }

    private BigDecimal converterTaxaAnualParaMensal(BigDecimal taxaAnualPercentual) {
        if (taxaAnualPercentual.signum() == 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal taxaAnualDecimal = taxaAnualPercentual.divide(CEM, MC);
        BigDecimal fatorAnual = BigDecimal.ONE.add(taxaAnualDecimal, MC);
        BigDecimal fatorMensal = raizN(fatorAnual, 12);
        return fatorMensal.subtract(BigDecimal.ONE, MC);
    }

    /**
     * Calcula a raiz n-ésima de um BigDecimal pelo método de Newton-Raphson.
     */
    private BigDecimal raizN(BigDecimal valor, int n) {
        BigDecimal nBd = BigDecimal.valueOf(n);
        BigDecimal nMmenos1 = BigDecimal.valueOf(n - 1);
        BigDecimal x = BigDecimal.valueOf(Math.pow(valor.doubleValue(), 1.0 / n));
        BigDecimal tolerancia = new BigDecimal("1E-30");

        for (int i = 0; i < 100; i++) {
            BigDecimal xElevado = x.pow(n - 1, MC);
            BigDecimal proximo = nMmenos1.multiply(x, MC)
                    .add(valor.divide(xElevado, MC), MC)
                    .divide(nBd, MC);
            if (proximo.subtract(x, MC).abs().compareTo(tolerancia) < 0) {
                return proximo;
            }
            x = proximo;
        }
        return x;
    }

    private BigDecimal arredondar(BigDecimal valor) {
        return valor.setScale(ESCALA_MONETARIA, RoundingMode.HALF_UP);
    }
}
