package com.estudo.ordensservico.dto;

import com.estudo.ordensservico.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EquipamentoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotBlank @Size(max = 255) String localizacao,
    @NotNull Boolean ativo
) {}
