package com.heloisa.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.heloisa.demo.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Integer> {}