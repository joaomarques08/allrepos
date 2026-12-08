package com.estudo.estoque.repository;

import com.estudo.estoque.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    List<Movimentacao> findByProduto_Id(Long produtoId);
    List<Movimentacao> findByStatus(StatusMovimentacao status);
    List<Movimentacao> findByProduto_IdAndStatus(Long produtoId, StatusMovimentacao status);
}
