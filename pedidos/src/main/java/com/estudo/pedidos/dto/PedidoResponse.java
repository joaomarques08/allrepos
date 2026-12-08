package com.estudo.pedidos.dto;

import com.estudo.pedidos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record PedidoResponse(
    Long id,
    String cliente,
    String emailCliente,
    Integer quantidade,
    LocalDateTime dataPedido,
    StatusPedido status,
    ProdutoResponse produto
) {}
