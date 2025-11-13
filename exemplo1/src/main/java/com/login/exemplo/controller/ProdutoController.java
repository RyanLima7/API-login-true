package com.login.exemplo.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.exemplo.dto.UsuarioResponseDTO;
import com.login.exemplo.entity.Produto;
import com.login.exemplo.entity.Usuario;
import com.login.exemplo.repositories.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("produto")

public class ProdutoController {

	@Autowired
	ProdutoRepository produtoRepository;

	@GetMapping("/{id}")
	public ResponseEntity<?> buscarId(@PathVariable int id) {
		Optional<Produto> produto = produtoRepository.findById(id);
		if (produto.isPresent()) {
			return ResponseEntity.ok(produto);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario nao encontrado");
		}
	}

//	// Busca todos
//	@GetMapping("/all")
//	public ResponseEntity<?> buscarTodos() {
//		return ResponseEntity.ok(produtoRepository.findAll());
//	}
	

//	@GetMapping(value = "listar/Fiama")
//	public List<ProdutoResponseDTO> buscarTodos() {
//		List<ProdutoResponseDTO> produto = produtoRepository.findAll();
//		List <UsuarioResponseDTO> buscarTodos = new ArrayList<>();
//		for (Produto produto : produto) {
//			listaDeUsuarios.add(new UsuarioResponseDTO(produto));
//		}
//		return buscarTodos;
//	}

	// Criar produto
//	@PostMapping("/criar")
//	public ResponseEntity<?> criarProduto(@Valid @RequestBody ProdutoRequestDTO produto) {
//		Produto novo = new Produto(produto.getNome(), produto.getPreco(), produto.getQuantidade());
//		
//		return ResponseEntity.ok(novo);
//
//	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteId(@PathVariable int id) {
		boolean produto = produtoRepository.existsById(id);
		if (produto) {
			produtoRepository.deleteById(id);
			return ResponseEntity.ok("Deletado com sucesso");
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto nao encontrado");
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> alterarProduto(@PathVariable int id, @RequestBody Produto produto) {
		Optional<Produto> novo = produtoRepository.findById(id);
		
		if (novo.isPresent()) {
			Produto produto1 = novo.get();

			produto1.setQuantidade(produto.getQuantidade());
			produtoRepository.save(produto1);
			return ResponseEntity.ok(produto1);
		} else {

			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Este Id nao existe");
		}
	}

}
