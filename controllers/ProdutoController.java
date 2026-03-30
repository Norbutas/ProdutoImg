package com.giovani.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.giovani.br.entities.Produto;
import com.giovani.br.services.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService produtoService;
	
	@Autowired
	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}
	
	@GetMapping("/home")
	public String paginaInicial() {
		return "index";
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Produto> getProduto(@PathVariable Long id){
		Produto produto = produtoService.getProdutoById(id);
		
		if(produto != null) {
			return ResponseEntity.ok(produto);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	public ResponseEntity<Produto> createProduto(@RequestPart("produto") Produto produto,
			@RequestPart("image")MultipartFile image) throws IOException {
		
		produto.setImage(image.getBytes());
		
		Produto produtoSalvo = produtoService.saveProduto(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
		
	}
	
	public List<Produto> getAllProdutos(){
		return produtoService.getAllProdutos();
	}
	
	@DeleteMapping("/{id}")
	public void deleteProduto(@PathVariable Long id) {
		produtoService.deleteProduto(id);
	}
}
