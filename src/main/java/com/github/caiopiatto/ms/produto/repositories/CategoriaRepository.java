package com.github.caiopiatto.ms.produto.repositories;

import com.github.caiopiatto.ms.produto.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository  extends JpaRepository<Categoria, Long> {
}
