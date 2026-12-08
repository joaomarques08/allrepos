package com.estudo.matriculas.dto;

import com.estudo.matriculas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusMatricula status
) {}
