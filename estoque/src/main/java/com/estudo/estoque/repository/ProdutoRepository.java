package com.estudo.estoque.repository;

import com.estudo.estoque.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
