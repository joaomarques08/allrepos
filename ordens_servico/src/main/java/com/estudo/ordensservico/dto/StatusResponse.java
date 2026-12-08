package com.estudo.ordensservico.dto;

import com.estudo.ordensservico.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusOrdemServico status
) {}
