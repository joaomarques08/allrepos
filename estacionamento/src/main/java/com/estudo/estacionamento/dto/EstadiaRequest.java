package com.estudo.estacionamento.dto;

import com.estudo.estacionamento.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EstadiaRequest(
    @NotBlank @Size(max = 255) String placa,
    @NotBlank @Size(max = 255) String responsavel,
    @NotNull LocalDateTime dataHoraEntrada,
    @NotNull LocalDateTime dataHoraSaida,
    @NotNull @Positive Long vagaId
) {}
