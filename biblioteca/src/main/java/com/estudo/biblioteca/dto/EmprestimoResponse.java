package com.estudo.biblioteca.dto;

import com.estudo.biblioteca.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EmprestimoResponse(
    Long id,
    String leitor,
    String emailLeitor,
    LocalDate dataEmprestimo,
    LocalDate dataPrevistaDevolucao,
    StatusEmprestimo status,
    LivroResponse livro
) {}
