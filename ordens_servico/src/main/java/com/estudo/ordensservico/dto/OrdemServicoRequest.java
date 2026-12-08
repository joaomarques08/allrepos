package com.estudo.ordensservico.dto;

import com.estudo.ordensservico.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record OrdemServicoRequest(
    @NotBlank @Size(max = 255) String responsavel,
    @NotBlank @Size(max = 255) String descricao,
    @NotNull LocalDateTime dataAbertura,
    @NotNull @Positive Long equipamentoId
) {}
