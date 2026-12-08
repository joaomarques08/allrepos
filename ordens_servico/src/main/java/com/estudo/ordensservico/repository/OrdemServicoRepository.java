package com.estudo.ordensservico.repository;

import com.estudo.ordensservico.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {
    List<OrdemServico> findByEquipamento_Id(Long equipamentoId);
    List<OrdemServico> findByStatus(StatusOrdemServico status);
    List<OrdemServico> findByEquipamento_IdAndStatus(Long equipamentoId, StatusOrdemServico status);

    @Query("""
        SELECT COUNT(r) FROM OrdemServico r
        WHERE r.equipamento.id = :parentId AND r.status IN :statuses
          AND r.id <> :ignorarId
        """)
    long contarOcupacao(@Param("parentId") Long parentId,
                        @Param("statuses") List<StatusOrdemServico> statuses,
                        @Param("ignorarId") Long ignorarId);
}
