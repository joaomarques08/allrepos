package com.estudo.hotel.dto;

import com.estudo.hotel.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record HospedagemResponse(
    Long id,
    String hospede,
    String emailHospede,
    Integer quantidadeHospedes,
    LocalDate dataEntrada,
    LocalDate dataSaida,
    StatusHospedagem status,
    QuartoResponse quarto
) {}
