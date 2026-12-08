package com.estudo.matriculas.repository;

import com.estudo.matriculas.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByCurso_Id(Long cursoId);
    List<Matricula> findByStatus(StatusMatricula status);
    List<Matricula> findByCurso_IdAndStatus(Long cursoId, StatusMatricula status);

    @Query("""
        SELECT COUNT(r) FROM Matricula r
        WHERE r.curso.id = :parentId AND r.status IN :statuses
          AND r.id <> :ignorarId
        """)
    long contarOcupacao(@Param("parentId") Long parentId,
                        @Param("statuses") List<StatusMatricula> statuses,
                        @Param("ignorarId") Long ignorarId);
}
