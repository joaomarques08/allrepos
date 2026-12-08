package com.estudo.eventos.controller;

import com.estudo.eventos.dto.*;
import com.estudo.eventos.service.*;
import com.estudo.eventos.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/inscricoes")
public class InscricaoController {
    private final InscricaoService service;
    public InscricaoController(InscricaoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InscricaoResponse cadastrar(@Valid @RequestBody InscricaoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<InscricaoResponse> listar(
            @RequestParam(required = false) Long eventoId,
            @RequestParam(required = false) StatusInscricao status) {
        return service.listar(eventoId, status);
    }
    @GetMapping("/{id}")
    public InscricaoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public InscricaoResponse atualizar(@PathVariable Long id, @Valid @RequestBody InscricaoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
