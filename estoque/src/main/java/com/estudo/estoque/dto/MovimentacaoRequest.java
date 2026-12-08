package com.estudo.estoque.dto;

import com.estudo.estoque.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record MovimentacaoRequest(
    @NotNull TipoMovimentacao tipo,
    @NotNull @Positive Integer quantidade,
    @NotNull LocalDateTime dataMovimentacao,
    @NotBlank @Size(max = 255) String motivo,
    @NotNull @Positive Long produtoId
) {}
