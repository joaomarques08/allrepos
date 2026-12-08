package com.estudo.estacionamento.dto;

import com.estudo.estacionamento.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record VagaRequest(
    @NotBlank @Size(max = 255) String numero,
    @NotBlank @Size(max = 255) String setor,
    @NotNull Boolean ativo
) {}
