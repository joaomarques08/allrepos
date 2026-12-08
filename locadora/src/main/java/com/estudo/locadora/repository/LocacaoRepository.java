package com.estudo.locadora.repository;

import com.estudo.locadora.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface LocacaoRepository extends JpaRepository<Locacao, Long> {
    List<Locacao> findByVeiculo_Id(Long veiculoId);
    List<Locacao> findByStatus(StatusLocacao status);
    List<Locacao> findByVeiculo_IdAndStatus(Long veiculoId, StatusLocacao status);

    @Query("""
        SELECT COUNT(r) FROM Locacao r
        WHERE r.veiculo.id = :parentId AND r.status = :status
          AND r.dataInicio < :fim AND r.dataFim > :inicio
          AND r.id <> :ignorarId
        """)
    long contarConflitos(@Param("parentId") Long parentId,
                         @Param("status") StatusLocacao status,
                         @Param("inicio") LocalDate inicio,
                         @Param("fim") LocalDate fim,
                         @Param("ignorarId") Long ignorarId);
}
