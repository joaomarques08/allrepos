package com.estudo.biblioteca.dto;

import com.estudo.biblioteca.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EmprestimoRequest(
    @NotBlank @Size(max = 255) String leitor,
    @NotBlank @Email @Size(max = 255) String emailLeitor,
    @NotNull LocalDate dataEmprestimo,
    @NotNull LocalDate dataPrevistaDevolucao,
    @NotNull @Positive Long livroId
) {}
