package com.estudo.eventos.dto;

import com.estudo.eventos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusInscricao status
) {}
