package com.estudo.biblioteca.repository;

import com.estudo.biblioteca.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.time.*;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    List<Emprestimo> findByLivro_Id(Long livroId);
    List<Emprestimo> findByStatus(StatusEmprestimo status);
    List<Emprestimo> findByLivro_IdAndStatus(Long livroId, StatusEmprestimo status);

    @Query("""
        SELECT COUNT(r) FROM Emprestimo r
        WHERE r.livro.id = :parentId AND r.status IN :statuses
          AND r.id <> :ignorarId
        """)
    long contarOcupacao(@Param("parentId") Long parentId,
                        @Param("statuses") List<StatusEmprestimo> statuses,
                        @Param("ignorarId") Long ignorarId);
}
