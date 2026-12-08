package com.estudo.consultasmedicas.dto;

import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record MedicoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotBlank @Size(max = 255) String especialidade,
    @NotNull Boolean ativo
) {}
