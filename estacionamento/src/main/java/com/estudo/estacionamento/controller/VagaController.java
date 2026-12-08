package com.estudo.estacionamento.controller;

import com.estudo.estacionamento.dto.*;
import com.estudo.estacionamento.service.*;
import com.estudo.estacionamento.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/vagas")
public class VagaController {
    private final VagaService service;
    public VagaController(VagaService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VagaResponse cadastrar(@Valid @RequestBody VagaRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<VagaResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public VagaResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
