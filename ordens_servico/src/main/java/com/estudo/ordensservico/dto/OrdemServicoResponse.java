package com.estudo.ordensservico.dto;

import com.estudo.ordensservico.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record OrdemServicoResponse(
    Long id,
    String responsavel,
    String descricao,
    LocalDateTime dataAbertura,
    StatusOrdemServico status,
    EquipamentoResponse equipamento
) {}
