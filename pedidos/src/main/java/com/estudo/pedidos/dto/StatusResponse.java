package com.estudo.pedidos.dto;

import com.estudo.pedidos.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusPedido status
) {}
