package com.estudo.locadora.controller;

import com.estudo.locadora.dto.*;
import com.estudo.locadora.service.*;
import com.estudo.locadora.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {
    private final VeiculoService service;
    public VeiculoController(VeiculoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VeiculoResponse cadastrar(@Valid @RequestBody VeiculoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<VeiculoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public VeiculoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
