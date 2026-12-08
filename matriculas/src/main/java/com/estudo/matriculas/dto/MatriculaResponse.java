package com.estudo.matriculas.dto;

import com.estudo.matriculas.entity.*;
import jakarta.validation.constraints.*;
import java.time.*;

public record MatriculaResponse(
    Long id,
    String aluno,
    String emailAluno,
    LocalDate dataMatricula,
    StatusMatricula status,
    CursoResponse curso
) {}
