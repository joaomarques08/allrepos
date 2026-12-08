package com.estudo.pedidos.repository;

import com.estudo.pedidos.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByProduto_Id(Long produtoId);
    List<Pedido> findByStatus(StatusPedido status);
    List<Pedido> findByProduto_IdAndStatus(Long produtoId, StatusPedido status);

    @Query("""
        SELECT COALESCE(SUM(r.quantidade), 0) FROM Pedido r
        WHERE r.produto.id = :parentId AND r.status IN :statuses
          AND r.id <> :ignorarId
        """)
    long contarOcupacao(@Param("parentId") Long parentId,
                        @Param("statuses") List<StatusPedido> statuses,
                        @Param("ignorarId") Long ignorarId);
}
