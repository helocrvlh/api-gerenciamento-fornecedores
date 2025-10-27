package com.heloisa.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.heloisa.demo.entities.Fornecedor;
import com.heloisa.demo.repository.FornecedorRepository;

@Service
public class FornecedorService {
    private final FornecedorRepository fornecedorRepository;

    @Autowired
    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
        return fornecedorRepository.save(fornecedor); 
    }

    public Fornecedor getFornecedorById(Integer id) {
        return fornecedorRepository.findById(id).orElse(null);
    }

    public List<Fornecedor> getAllFornecedores() {
        return fornecedorRepository.findAll(); 
    }

    public void deletarFornecedor(Integer id) {
        fornecedorRepository.deleteById(id); 
    }

    public Fornecedor updateFornecedor(Integer id, Fornecedor fornecedorAtualizado) {
        Optional<Fornecedor> fornecedorOptional = fornecedorRepository.findById(id);
        if (fornecedorOptional.isPresent()) {
            Fornecedor fornecedor = fornecedorOptional.get();
            fornecedor.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
            fornecedor.setNomeFantasia(fornecedorAtualizado.getNomeFantasia());
            fornecedor.setCnpj(fornecedorAtualizado.getCnpj());
            fornecedor.setEndereco(fornecedorAtualizado.getEndereco());
            fornecedor.setFone(fornecedorAtualizado.getFone());
            fornecedor.setEmail(fornecedorAtualizado.getEmail());
            fornecedor.setInscricaoEstadual(fornecedorAtualizado.getInscricaoEstadual());
            return fornecedorRepository.save(fornecedor);
        } else {
            return null; 
        }
    }
}
