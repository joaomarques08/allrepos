package com.estudo.hotel.controller;

import com.estudo.hotel.dto.*;
import com.estudo.hotel.service.*;
import com.estudo.hotel.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/hospedagens")
public class HospedagemController {
    private final HospedagemService service;
    public HospedagemController(HospedagemService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HospedagemResponse cadastrar(@Valid @RequestBody HospedagemRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<HospedagemResponse> listar(
            @RequestParam(required = false) Long quartoId,
            @RequestParam(required = false) StatusHospedagem status) {
        return service.listar(quartoId, status);
    }
    @GetMapping("/{id}")
    public HospedagemResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public HospedagemResponse atualizar(@PathVariable Long id, @Valid @RequestBody HospedagemRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }

    @PatchMapping("/{id}/conclusao")
    public StatusResponse concluir(@PathVariable Long id) { return service.concluir(id); }
}
