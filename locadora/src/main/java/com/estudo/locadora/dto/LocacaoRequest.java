package com.estudo.locadora.dto;

import com.estudo.locadora.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record LocacaoRequest(
    @NotBlank @Size(max = 255) String cliente,
    @NotBlank @Email @Size(max = 255) String emailCliente,
    @NotNull LocalDate dataInicio,
    @NotNull LocalDate dataFim,
    @NotNull @Positive Long veiculoId
) {}
