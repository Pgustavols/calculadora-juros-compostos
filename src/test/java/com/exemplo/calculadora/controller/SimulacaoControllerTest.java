package com.exemplo.calculadora.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SimulacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarSimulacaoValida() throws Exception {
        String json = """
                {
                  "capitalInicial": 1000.00,
                  "aporteMensal": 500.00,
                  "taxaAnualPercentual": 12.0,
                  "meses": 60
                }
                """;

        mockMvc.perform(post("/api/simulacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalInvestido").value(31000.00))
                .andExpect(jsonPath("$.totalJuros").value(10932.98))
                .andExpect(jsonPath("$.montanteFinal").value(41932.98))
                .andExpect(jsonPath("$.evolucaoMensal.length()").value(60));
    }

    @Test
    void deveRetornar400ParaDadosInvalidos() throws Exception {
        String json = """
                {
                  "capitalInicial": -100.00,
                  "aporteMensal": 500.00,
                  "taxaAnualPercentual": 12.0,
                  "meses": 0
                }
                """;

        mockMvc.perform(post("/api/simulacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}
