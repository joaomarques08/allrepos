package com.estudo.hotel.repository;

import com.estudo.hotel.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface HospedagemRepository extends JpaRepository<Hospedagem, Long> {
    List<Hospedagem> findByQuarto_Id(Long quartoId);
    List<Hospedagem> findByStatus(StatusHospedagem status);
    List<Hospedagem> findByQuarto_IdAndStatus(Long quartoId, StatusHospedagem status);

    @Query("""
        SELECT COUNT(r) FROM Hospedagem r
        WHERE r.quarto.id = :parentId AND r.status = :status
          AND r.dataEntrada < :fim AND r.dataSaida > :inicio
          AND r.id <> :ignorarId
        """)
    long contarConflitos(@Param("parentId") Long parentId,
                         @Param("status") StatusHospedagem status,
                         @Param("inicio") LocalDate inicio,
                         @Param("fim") LocalDate fim,
                         @Param("ignorarId") Long ignorarId);
}
