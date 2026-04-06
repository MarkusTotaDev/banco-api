package com.banco.bancoapi.repository;

import com.banco.bancoapi.model.ContaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContaBancariaRepository extends JpaRepository<ContaBancaria, Long> {

    Optional<ContaBancaria> findByCpf(String cpf);
    Optional<ContaBancaria> findByNumeroConta(String numeroConta);
    List<ContaBancaria> findByAtivaTrue();
    List<ContaBancaria> findByTipoConta(ContaBancaria.TipoConta tipoConta);
    boolean existsByCpf(String cpf);
}
