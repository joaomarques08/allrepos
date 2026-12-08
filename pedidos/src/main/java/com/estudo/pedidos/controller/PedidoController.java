package com.estudo.pedidos.controller;

import com.estudo.pedidos.dto.*;
import com.estudo.pedidos.service.*;
import com.estudo.pedidos.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    public PedidoController(PedidoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse cadastrar(@Valid @RequestBody PedidoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<PedidoResponse> listar(
            @RequestParam(required = false) Long produtoId,
            @RequestParam(required = false) StatusPedido status) {
        return service.listar(produtoId, status);
    }
    @GetMapping("/{id}")
    public PedidoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public PedidoResponse atualizar(@PathVariable Long id, @Valid @RequestBody PedidoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/finalizacao")
    public StatusResponse finalizar(@PathVariable Long id) { return service.finalizar(id); }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
