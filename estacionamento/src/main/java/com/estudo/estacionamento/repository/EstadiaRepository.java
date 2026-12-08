package com.estudo.estacionamento.repository;

import com.estudo.estacionamento.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface EstadiaRepository extends JpaRepository<Estadia, Long> {
    List<Estadia> findByVaga_Id(Long vagaId);
    List<Estadia> findByStatus(StatusEstadia status);
    List<Estadia> findByVaga_IdAndStatus(Long vagaId, StatusEstadia status);

    @Query("""
        SELECT COUNT(r) FROM Estadia r
        WHERE r.vaga.id = :parentId AND r.status = :status
          AND r.dataHoraEntrada < :fim AND r.dataHoraSaida > :inicio
          AND r.id <> :ignorarId
        """)
    long contarConflitos(@Param("parentId") Long parentId,
                         @Param("status") StatusEstadia status,
                         @Param("inicio") LocalDateTime inicio,
                         @Param("fim") LocalDateTime fim,
                         @Param("ignorarId") Long ignorarId);
}
