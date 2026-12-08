package com.estudo.hotel.dto;

import com.estudo.hotel.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record HospedagemRequest(
    @NotBlank @Size(max = 255) String hospede,
    @NotBlank @Email @Size(max = 255) String emailHospede,
    @NotNull @Positive Integer quantidadeHospedes,
    @NotNull LocalDate dataEntrada,
    @NotNull LocalDate dataSaida,
    @NotNull @Positive Long quartoId
) {}
