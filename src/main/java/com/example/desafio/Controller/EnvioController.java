package com.example.desafio.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import com.example.desafio.DTO.RequestEnvioDTO;
import com.example.desafio.DTO.ResponseEnvioDTO;
import com.example.desafio.Entities.EnvioModel;
import com.example.desafio.Service.EnvioService;

@RestController
@RequestMapping("/envio")
public class EnvioController {

    private final EnvioService envioService;

    public EnvioController(EnvioService envioService) {
        this.envioService = envioService;
    }

    @PostMapping("/calcular-frete")
    public ResponseEntity<Object> calcularFrete(@RequestBody RequestEnvioDTO envio) {
        try {
            ResponseEnvioDTO resposta = envioService.calcularFrete(envio);
            return ResponseEntity.ok(resposta);
        } catch (IllegalArgumentException e) {
            // Retorna apenas a mensagem de erro quando CEP é inválido
            return ResponseEntity.badRequest().body(Map.of("mensagem", e.getMessage()));
        }
    }

    @GetMapping
    public List<EnvioModel> obterTodosEnvios() {
        return envioService.obterTodosEnvios();
    }
}
