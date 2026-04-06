package com.banco.bancoapi.service;

import com.banco.bancoapi.dto.ContaBancariaRequest;
import com.banco.bancoapi.model.ContaBancaria;
import com.banco.bancoapi.repository.ContaBancariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ContaBancariaService {

    @Autowired
    private ContaBancariaRepository repository;

    public ContaBancaria criar(ContaBancariaRequest request) {
        if (repository.existsByCpf(request.getCpf())) {
            throw new RuntimeException("Já existe uma conta cadastrada com este CPF.");
        }
        ContaBancaria conta = new ContaBancaria();
        conta.setNomeTitular(request.getNomeTitular());
        conta.setCpf(request.getCpf());
        conta.setSaldo(request.getSaldo());
        conta.setTipoConta(request.getTipoConta());
        return repository.save(conta);
    }

    public List<ContaBancaria> listarTodas() {
        return repository.findAll();
    }

    public List<ContaBancaria> listarAtivas() {
        return repository.findByAtivaTrue();
    }

    public ContaBancaria buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada com ID: " + id));
    }

    public ContaBancaria buscarPorCpf(String cpf) {
        return repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada com CPF: " + cpf));
    }

    public ContaBancaria atualizar(Long id, ContaBancariaRequest request) {
        ContaBancaria conta = buscarPorId(id);
        if (!conta.getCpf().equals(request.getCpf()) && repository.existsByCpf(request.getCpf())) {
            throw new RuntimeException("Já existe uma conta cadastrada com este CPF.");
        }
        conta.setNomeTitular(request.getNomeTitular());
        conta.setCpf(request.getCpf());
        conta.setSaldo(request.getSaldo());
        conta.setTipoConta(request.getTipoConta());
        return repository.save(conta);
    }

    public void desativar(Long id) {
        ContaBancaria conta = buscarPorId(id);
        conta.setAtiva(false);
        repository.save(conta);
    }

    public ContaBancaria depositar(Long id, BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("O valor do depósito deve ser maior que zero.");
        }
        ContaBancaria conta = buscarPorId(id);
        conta.setSaldo(conta.getSaldo().add(valor));
        return repository.save(conta);
    }

    public ContaBancaria sacar(Long id, BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("O valor do saque deve ser maior que zero.");
        }
        ContaBancaria conta = buscarPorId(id);
        if (conta.getSaldo().compareTo(valor) < 0) {
            throw new RuntimeException("Saldo insuficiente.");
        }
        conta.setSaldo(conta.getSaldo().subtract(valor));
        return repository.save(conta);
    }
}
