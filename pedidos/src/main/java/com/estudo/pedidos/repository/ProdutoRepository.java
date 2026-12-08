package com.estudo.pedidos.repository;

import com.estudo.pedidos.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {}
