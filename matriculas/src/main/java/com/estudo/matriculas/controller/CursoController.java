package com.estudo.matriculas.controller;

import com.estudo.matriculas.dto.*;
import com.estudo.matriculas.service.*;
import com.estudo.matriculas.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {
    private final CursoService service;
    public CursoController(CursoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoResponse cadastrar(@Valid @RequestBody CursoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<CursoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public CursoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
