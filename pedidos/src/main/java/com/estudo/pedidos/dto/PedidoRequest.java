package com.estudo.pedidos.dto;

import com.estudo.pedidos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record PedidoRequest(
    @NotBlank @Size(max = 255) String cliente,
    @NotBlank @Email @Size(max = 255) String emailCliente,
    @NotNull @Positive Integer quantidade,
    @NotNull LocalDateTime dataPedido,
    @NotNull @Positive Long produtoId
) {}
