package com.estudo.locadora.dto;

import com.estudo.locadora.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusLocacao status
) {}
