package com.estudo.matriculas.dto;

import com.estudo.matriculas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record MatriculaRequest(
    @NotBlank @Size(max = 255) String aluno,
    @NotBlank @Email @Size(max = 255) String emailAluno,
    @NotNull LocalDate dataMatricula,
    @NotNull @Positive Long cursoId
) {}
