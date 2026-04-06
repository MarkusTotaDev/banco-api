package com.banco.bancoapi.dto;

import com.banco.bancoapi.model.ContaBancaria;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ContaBancariaRequest {

    @NotBlank(message = "O nome do titular é obrigatório")
    private String nomeTitular;

    @NotBlank(message = "O CPF é obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
    private String cpf;

    @NotNull(message = "O saldo inicial é obrigatório")
    @DecimalMin(value = "0.0", message = "O saldo não pode ser negativo")
    private BigDecimal saldo;

    @NotNull(message = "O tipo de conta é obrigatório (CORRENTE ou POUPANCA)")
    private ContaBancaria.TipoConta tipoConta;

    public String getNomeTitular() { return nomeTitular; }
    public void setNomeTitular(String nomeTitular) { this.nomeTitular = nomeTitular; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }

    public ContaBancaria.TipoConta getTipoConta() { return tipoConta; }
    public void setTipoConta(ContaBancaria.TipoConta tipoConta) { this.tipoConta = tipoConta; }
}
