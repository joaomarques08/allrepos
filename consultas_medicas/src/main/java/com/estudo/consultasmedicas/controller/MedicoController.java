package com.estudo.consultasmedicas.controller;

import com.estudo.consultasmedicas.dto.*;
import com.estudo.consultasmedicas.service.*;
import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
    private final MedicoService service;
    public MedicoController(MedicoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MedicoResponse cadastrar(@Valid @RequestBody MedicoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<MedicoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public MedicoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
