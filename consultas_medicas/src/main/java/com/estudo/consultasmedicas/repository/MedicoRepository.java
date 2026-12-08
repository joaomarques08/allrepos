package com.estudo.consultasmedicas.repository;

import com.estudo.consultasmedicas.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicoRepository extends JpaRepository<Medico, Long> {}
