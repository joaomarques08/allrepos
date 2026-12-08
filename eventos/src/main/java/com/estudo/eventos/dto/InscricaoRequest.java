package com.estudo.eventos.dto;

import com.estudo.eventos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record InscricaoRequest(
    @NotBlank @Size(max = 255) String participante,
    @NotBlank @Email @Size(max = 255) String emailParticipante,
    @NotNull @Positive Integer quantidade,
    @NotNull @Positive Long eventoId
) {}
