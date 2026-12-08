package com.estudo.biblioteca.repository;

import com.estudo.biblioteca.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {}
