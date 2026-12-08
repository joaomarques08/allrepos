package com.estudo.consultasmedicas.controller;

import com.estudo.consultasmedicas.dto.*;
import com.estudo.consultasmedicas.service.*;
import com.estudo.consultasmedicas.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {
    private final ConsultaService service;
    public ConsultaController(ConsultaService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConsultaResponse cadastrar(@Valid @RequestBody ConsultaRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<ConsultaResponse> listar(
            @RequestParam(required = false) Long medicoId,
            @RequestParam(required = false) StatusConsulta status) {
        return service.listar(medicoId, status);
    }
    @GetMapping("/{id}")
    public ConsultaResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public ConsultaResponse atualizar(@PathVariable Long id, @Valid @RequestBody ConsultaRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }

    @PatchMapping("/{id}/realizacao")
    public StatusResponse realizar(@PathVariable Long id) { return service.realizar(id); }
}
