package com.banco.bancoapi.controller;

import com.banco.bancoapi.dto.ContaBancariaRequest;
import com.banco.bancoapi.model.ContaBancaria;
import com.banco.bancoapi.service.ContaBancariaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contas")
public class ContaBancariaController {

    @Autowired
    private ContaBancariaService service;

    @PostMapping
    public ResponseEntity<ContaBancaria> criar(@Valid @RequestBody ContaBancariaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public ResponseEntity<List<ContaBancaria>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/ativas")
    public ResponseEntity<List<ContaBancaria>> listarAtivas() {
        return ResponseEntity.ok(service.listarAtivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaBancaria> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<ContaBancaria> buscarPorCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(service.buscarPorCpf(cpf));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaBancaria> atualizar(@PathVariable Long id, @Valid @RequestBody ContaBancariaRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> desativar(@PathVariable Long id) {
        service.desativar(id);
        return ResponseEntity.ok(Map.of("mensagem", "Conta desativada com sucesso."));
    }

    @PatchMapping("/{id}/depositar")
    public ResponseEntity<ContaBancaria> depositar(@PathVariable Long id, @RequestParam BigDecimal valor) {
        return ResponseEntity.ok(service.depositar(id, valor));
    }

    @PatchMapping("/{id}/sacar")
    public ResponseEntity<ContaBancaria> sacar(@PathVariable Long id, @RequestParam BigDecimal valor) {
        return ResponseEntity.ok(service.sacar(id, valor));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleErro(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("erro", ex.getMessage()));
    }
}
