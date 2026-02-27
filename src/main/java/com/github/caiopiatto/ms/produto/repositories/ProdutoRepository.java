package com.github.caiopiatto.ms.produto.repositories;

import com.github.caiopiatto.ms.produto.entities.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
