package com.heloisa.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heloisa.demo.entities.Fornecedor;
import com.heloisa.demo.service.FornecedorService;

@RestController
@RequestMapping("/Fornecedor")
public class FornecedorController {
	private final FornecedorService fornecedorService;

	@Autowired
	public FornecedorController(FornecedorService fornecedorService) {
		this.fornecedorService = fornecedorService;
	}

	@PostMapping
	public Fornecedor criarFornecedor(@RequestBody Fornecedor fornecedor) {
		return fornecedorService.salvarFornecedor(fornecedor);
	}
	
	@GetMapping("/{id}")
	public Fornecedor buscaFornecedorPorId(@PathVariable Integer id) {
		return fornecedorService.getFornecedorById(id);
	}
	
	@GetMapping
	public List<Fornecedor> listarTodosFornecedores() {
		return fornecedorService.getAllFornecedores();
	}
	
	@DeleteMapping("/{id}")
	public void deleFornecedor(@PathVariable Integer id) {
		fornecedorService.deletarFornecedor(id);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Fornecedor> atualizaProduto(@PathVariable Integer id, @RequestBody Fornecedor fornecedor){
		Fornecedor atualizado = fornecedorService.updateFornecedor(id, fornecedor);
		if (atualizado != null) {
			return ResponseEntity.ok(atualizado);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

}
