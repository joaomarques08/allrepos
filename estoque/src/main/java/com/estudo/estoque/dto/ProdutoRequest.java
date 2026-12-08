package com.estudo.estoque.dto;

import com.estudo.estoque.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ProdutoRequest(
    @NotBlank @Size(max = 255) String nome,
    @NotBlank @Size(max = 255) String codigo,
    @NotNull @PositiveOrZero Integer estoque,
    @NotNull Boolean ativo
) {}
