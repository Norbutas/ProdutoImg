package com.giovani.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovani.br.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
