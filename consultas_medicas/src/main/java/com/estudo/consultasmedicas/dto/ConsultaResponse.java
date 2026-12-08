package com.estudo.consultasmedicas.dto;

import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ConsultaResponse(
    Long id,
    String paciente,
    String emailPaciente,
    LocalDateTime dataHoraInicio,
    LocalDateTime dataHoraFim,
    String motivo,
    StatusConsulta status,
    MedicoResponse medico
) {}
