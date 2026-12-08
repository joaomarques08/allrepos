package com.estudo.consultasmedicas.dto;

import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusConsulta status
) {}
