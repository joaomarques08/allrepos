package com.estudo.locadora.dto;

import com.estudo.locadora.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record VeiculoRequest(
    @NotBlank @Size(max = 255) String placa,
    @NotBlank @Size(max = 255) String modelo,
    @NotNull Boolean ativo
) {}
