package com.estudo.consultasmedicas.dto;

import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ConsultaRequest(
    @NotBlank @Size(max = 255) String paciente,
    @NotBlank @Email @Size(max = 255) String emailPaciente,
    @NotNull LocalDateTime dataHoraInicio,
    @NotNull LocalDateTime dataHoraFim,
    @NotBlank @Size(max = 255) String motivo,
    @NotNull @Positive Long medicoId
) {}
