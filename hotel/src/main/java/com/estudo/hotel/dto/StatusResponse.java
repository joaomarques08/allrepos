package com.estudo.hotel.dto;

import com.estudo.hotel.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusHospedagem status
) {}
