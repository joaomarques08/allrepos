package com.estudo.estacionamento.dto;

import com.estudo.estacionamento.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EstadiaResponse(
    Long id,
    String placa,
    String responsavel,
    LocalDateTime dataHoraEntrada,
    LocalDateTime dataHoraSaida,
    StatusEstadia status,
    VagaResponse vaga
) {}
