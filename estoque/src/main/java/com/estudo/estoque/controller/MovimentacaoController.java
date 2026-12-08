package com.estudo.estoque.controller;

import com.estudo.estoque.dto.*;
import com.estudo.estoque.service.*;
import com.estudo.estoque.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {
    private final MovimentacaoService service;
    public MovimentacaoController(MovimentacaoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentacaoResponse cadastrar(@Valid @RequestBody MovimentacaoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<MovimentacaoResponse> listar(
            @RequestParam(required = false) Long produtoId,
            @RequestParam(required = false) StatusMovimentacao status) {
        return service.listar(produtoId, status);
    }
    @GetMapping("/{id}")
    public MovimentacaoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public MovimentacaoResponse atualizar(@PathVariable Long id, @Valid @RequestBody MovimentacaoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
