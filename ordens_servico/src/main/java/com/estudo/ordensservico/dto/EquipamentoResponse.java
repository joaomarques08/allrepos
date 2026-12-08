package com.estudo.ordensservico.dto;

import com.estudo.ordensservico.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record EquipamentoResponse(
    Long id,
    String nome,
    String localizacao,
    Boolean ativo
) {}
