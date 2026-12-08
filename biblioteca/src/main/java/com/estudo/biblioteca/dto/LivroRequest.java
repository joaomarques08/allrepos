package com.estudo.biblioteca.dto;

import com.estudo.biblioteca.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record LivroRequest(
    @NotBlank @Size(max = 255) String titulo,
    @NotBlank @Size(max = 255) String autor,
    @NotNull @Positive Integer exemplares,
    @NotNull Boolean ativo
) {}
