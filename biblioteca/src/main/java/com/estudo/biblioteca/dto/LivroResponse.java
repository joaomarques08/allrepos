package com.estudo.biblioteca.dto;

import com.estudo.biblioteca.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record LivroResponse(
    Long id,
    String titulo,
    String autor,
    Integer exemplares,
    Boolean ativo
) {}
