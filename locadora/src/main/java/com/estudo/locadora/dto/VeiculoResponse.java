package com.estudo.locadora.dto;

import com.estudo.locadora.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record VeiculoResponse(
    Long id,
    String placa,
    String modelo,
    Boolean ativo
) {}
