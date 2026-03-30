package com.giovani.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giovani.br.entities.Produto;
import com.giovani.br.repositories.ProdutoRepository;

@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;
	
	@Autowired
	private ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository; 
	}
	
	public Produto getProdutoById(Long id) {
		return produtoRepository.findById(id).orElse(null);
	}
	
	public List<Produto> getAllProdutos(){
		return produtoRepository.findAll();
	}
	
	public Produto saveProduto(Produto produto) {
		return produtoRepository.save(produto);
	}
	
	public void deleteProduto(Long id) {
		produtoRepository.deleteById(id);
	}
	
}
