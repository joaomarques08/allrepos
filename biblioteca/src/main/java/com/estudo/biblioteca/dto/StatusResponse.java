package com.estudo.biblioteca.dto;

import com.estudo.biblioteca.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record StatusResponse(
    Long id,
    StatusEmprestimo status
) {}
