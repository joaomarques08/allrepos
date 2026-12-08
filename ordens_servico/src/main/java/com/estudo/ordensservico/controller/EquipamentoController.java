package com.estudo.ordensservico.controller;

import com.estudo.ordensservico.dto.*;
import com.estudo.ordensservico.service.*;
import com.estudo.ordensservico.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/equipamentos")
public class EquipamentoController {
    private final EquipamentoService service;
    public EquipamentoController(EquipamentoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipamentoResponse cadastrar(@Valid @RequestBody EquipamentoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<EquipamentoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public EquipamentoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
