package com.estudo.matriculas.dto;

import com.estudo.matriculas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record CursoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotBlank @Size(max = 255) String turno,
    @NotNull @Positive Integer vagas,
    @NotNull Boolean ativo
) {}
