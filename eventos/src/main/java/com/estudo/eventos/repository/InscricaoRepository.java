package com.estudo.eventos.repository;

import com.estudo.eventos.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface InscricaoRepository extends JpaRepository<Inscricao, Long> {
    List<Inscricao> findByEvento_Id(Long eventoId);
    List<Inscricao> findByStatus(StatusInscricao status);
    List<Inscricao> findByEvento_IdAndStatus(Long eventoId, StatusInscricao status);

    @Query("""
        SELECT COALESCE(SUM(r.quantidade), 0) FROM Inscricao r
        WHERE r.evento.id = :parentId AND r.status IN :statuses
          AND r.id <> :ignorarId
        """)
    long contarOcupacao(@Param("parentId") Long parentId,
                        @Param("statuses") List<StatusInscricao> statuses,
                        @Param("ignorarId") Long ignorarId);
}
