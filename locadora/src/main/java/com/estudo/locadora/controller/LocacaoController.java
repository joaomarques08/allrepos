package com.estudo.locadora.controller;

import com.estudo.locadora.dto.*;
import com.estudo.locadora.service.*;
import com.estudo.locadora.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/locacoes")
public class LocacaoController {
    private final LocacaoService service;
    public LocacaoController(LocacaoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LocacaoResponse cadastrar(@Valid @RequestBody LocacaoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<LocacaoResponse> listar(
            @RequestParam(required = false) Long veiculoId,
            @RequestParam(required = false) StatusLocacao status) {
        return service.listar(veiculoId, status);
    }
    @GetMapping("/{id}")
    public LocacaoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public LocacaoResponse atualizar(@PathVariable Long id, @Valid @RequestBody LocacaoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }

    @PatchMapping("/{id}/finalizacao")
    public StatusResponse finalizar(@PathVariable Long id) { return service.finalizar(id); }
}
