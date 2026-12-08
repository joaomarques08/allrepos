package com.estudo.consultasmedicas.repository;

import com.estudo.consultasmedicas.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    List<Consulta> findByMedico_Id(Long medicoId);
    List<Consulta> findByStatus(StatusConsulta status);
    List<Consulta> findByMedico_IdAndStatus(Long medicoId, StatusConsulta status);

    @Query("""
        SELECT COUNT(r) FROM Consulta r
        WHERE r.medico.id = :parentId AND r.status = :status
          AND r.dataHoraInicio < :fim AND r.dataHoraFim > :inicio
          AND r.id <> :ignorarId
        """)
    long contarConflitos(@Param("parentId") Long parentId,
                         @Param("status") StatusConsulta status,
                         @Param("inicio") LocalDateTime inicio,
                         @Param("fim") LocalDateTime fim,
                         @Param("ignorarId") Long ignorarId);
}
