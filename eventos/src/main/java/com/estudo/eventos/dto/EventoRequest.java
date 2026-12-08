package com.estudo.eventos.dto;

import com.estudo.eventos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EventoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotNull LocalDateTime dataEvento,
    @NotNull @Positive Integer capacidade,
    @NotNull Boolean ativo
) {}
