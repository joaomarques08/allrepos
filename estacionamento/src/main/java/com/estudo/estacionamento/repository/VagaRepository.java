package com.estudo.estacionamento.repository;

import com.estudo.estacionamento.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VagaRepository extends JpaRepository<Vaga, Long> {}
