package com.estudo.ordensservico.controller;

import com.estudo.ordensservico.dto.*;
import com.estudo.ordensservico.service.*;
import com.estudo.ordensservico.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ordens-servico")
public class OrdemServicoController {
    private final OrdemServicoService service;
    public OrdemServicoController(OrdemServicoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrdemServicoResponse cadastrar(@Valid @RequestBody OrdemServicoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<OrdemServicoResponse> listar(
            @RequestParam(required = false) Long equipamentoId,
            @RequestParam(required = false) StatusOrdemServico status) {
        return service.listar(equipamentoId, status);
    }
    @GetMapping("/{id}")
    public OrdemServicoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public OrdemServicoResponse atualizar(@PathVariable Long id, @Valid @RequestBody OrdemServicoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/inicio")
    public StatusResponse iniciar(@PathVariable Long id) { return service.iniciar(id); }

    @PatchMapping("/{id}/conclusao")
    public StatusResponse concluir(@PathVariable Long id) { return service.concluir(id); }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
