package com.example.atividadeTestesUnitarios.repository;

import com.example.atividadeTestesUnitarios.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
