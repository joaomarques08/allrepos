package com.estudo.hotel.dto;

import com.estudo.hotel.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record QuartoResponse(
    Long id,
    String numero,
    String categoria,
    Integer capacidade,
    Boolean ativo
) {}
