package com.exemplo.calculadora.controller;

import com.exemplo.calculadora.dto.SimulacaoRequest;
import com.exemplo.calculadora.dto.SimulacaoResponse;
import com.exemplo.calculadora.service.CalculadoraService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/simulacoes")
public class SimulacaoController {

    private final CalculadoraService calculadoraService;

    public SimulacaoController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping
    public ResponseEntity<SimulacaoResponse> simular(@Valid @RequestBody SimulacaoRequest request) {
        return ResponseEntity.ok(calculadoraService.simular(request));
    }
}
