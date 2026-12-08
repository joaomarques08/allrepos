package com.estudo.pedidos.dto;

import com.estudo.pedidos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ProdutoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotBlank @Size(max = 255) String descricao,
    @NotNull @PositiveOrZero Integer estoque,
    @NotNull Boolean ativo
) {}
