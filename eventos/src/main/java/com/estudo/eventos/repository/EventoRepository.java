package com.estudo.eventos.repository;

import com.estudo.eventos.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {}
