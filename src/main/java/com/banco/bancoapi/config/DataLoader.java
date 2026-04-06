package com.banco.bancoapi.config;

import com.banco.bancoapi.model.ContaBancaria;
import com.banco.bancoapi.repository.ContaBancariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ContaBancariaRepository repository;

    @Override
    public void run(String... args) {
        ContaBancaria c1 = new ContaBancaria();
        c1.setNomeTitular("João Silva");
        c1.setCpf("12345678901");
        c1.setSaldo(new BigDecimal("1500.00"));
        c1.setTipoConta(ContaBancaria.TipoConta.CORRENTE);

        ContaBancaria c2 = new ContaBancaria();
        c2.setNomeTitular("Maria Souza");
        c2.setCpf("98765432100");
        c2.setSaldo(new BigDecimal("3200.50"));
        c2.setTipoConta(ContaBancaria.TipoConta.POUPANCA);

        ContaBancaria c3 = new ContaBancaria();
        c3.setNomeTitular("Carlos Oliveira");
        c3.setCpf("11122233344");
        c3.setSaldo(new BigDecimal("800.00"));
        c3.setTipoConta(ContaBancaria.TipoConta.CORRENTE);

        repository.save(c1);
        repository.save(c2);
        repository.save(c3);

        System.out.println("✅ Dados de exemplo carregados com sucesso!");
    }
}
