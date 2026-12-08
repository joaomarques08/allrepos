package com.estudo.eventos.dto;

import com.estudo.eventos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EventoResponse(
    Long id,
    String nome,
    LocalDateTime dataEvento,
    Integer capacidade,
    Boolean ativo
) {}
