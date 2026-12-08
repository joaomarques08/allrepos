package com.estudo.pedidos.dto;

import com.estudo.pedidos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record ProdutoResponse(
    Long id,
    String nome,
    String descricao,
    Integer estoque,
    Boolean ativo
) {}
