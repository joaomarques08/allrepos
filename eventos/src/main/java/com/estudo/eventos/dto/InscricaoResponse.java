package com.estudo.eventos.dto;

import com.estudo.eventos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record InscricaoResponse(
    Long id,
    String participante,
    String emailParticipante,
    Integer quantidade,
    StatusInscricao status,
    EventoResponse evento
) {}
