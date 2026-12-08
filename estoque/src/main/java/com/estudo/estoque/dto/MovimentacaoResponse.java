package com.estudo.estoque.dto;

import com.estudo.estoque.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record MovimentacaoResponse(
    Long id,
    TipoMovimentacao tipo,
    Integer quantidade,
    LocalDateTime dataMovimentacao,
    String motivo,
    StatusMovimentacao status,
    ProdutoResponse produto
) {}
