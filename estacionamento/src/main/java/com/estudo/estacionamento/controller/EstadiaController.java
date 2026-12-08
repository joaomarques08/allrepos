package com.estudo.estacionamento.controller;

import com.estudo.estacionamento.dto.*;
import com.estudo.estacionamento.service.*;
import com.estudo.estacionamento.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/estadias")
public class EstadiaController {
    private final EstadiaService service;
    public EstadiaController(EstadiaService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EstadiaResponse cadastrar(@Valid @RequestBody EstadiaRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<EstadiaResponse> listar(
            @RequestParam(required = false) Long vagaId,
            @RequestParam(required = false) StatusEstadia status) {
        return service.listar(vagaId, status);
    }
    @GetMapping("/{id}")
    public EstadiaResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public EstadiaResponse atualizar(@PathVariable Long id, @Valid @RequestBody EstadiaRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/finalizacao")
    public StatusResponse finalizar(@PathVariable Long id) { return service.finalizar(id); }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
