package com.estudo.matriculas.dto;

import com.estudo.matriculas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record CursoResponse(
    Long id,
    String nome,
    String turno,
    Integer vagas,
    Boolean ativo
) {}
