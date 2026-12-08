package com.estudo.locadora.dto;

import com.estudo.locadora.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record LocacaoResponse(
    Long id,
    String cliente,
    String emailCliente,
    LocalDate dataInicio,
    LocalDate dataFim,
    StatusLocacao status,
    VeiculoResponse veiculo
) {}
