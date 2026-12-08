package com.estudo.hotel.dto;

import com.estudo.hotel.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record QuartoRequest(
    @NotBlank @Size(max = 255) String numero,
    @NotBlank @Size(max = 255) String categoria,
    @NotNull @Positive Integer capacidade,
    @NotNull Boolean ativo
) {}
