package com.estudo.matriculas.repository;

import com.estudo.matriculas.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {}
