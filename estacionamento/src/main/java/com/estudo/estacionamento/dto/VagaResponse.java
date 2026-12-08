package com.estudo.estacionamento.dto;

import com.estudo.estacionamento.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record VagaResponse(
    Long id,
    String numero,
    String setor,
    Boolean ativo
) {}
