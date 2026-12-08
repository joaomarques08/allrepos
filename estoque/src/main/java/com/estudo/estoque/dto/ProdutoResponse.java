package com.estudo.estoque.dto;

import com.estudo.estoque.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ProdutoResponse(
    Long id,
    String nome,
    String codigo,
    Integer estoque,
    Boolean ativo
) {}
