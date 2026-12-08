package com.estudo.estacionamento.dto;

import com.estudo.estacionamento.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusEstadia status
) {}
