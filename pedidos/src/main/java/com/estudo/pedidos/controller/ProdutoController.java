package com.estudo.pedidos.controller;

import com.estudo.pedidos.dto.*;
import com.estudo.pedidos.service.*;
import com.estudo.pedidos.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;
    public ProdutoController(ProdutoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoResponse cadastrar(@Valid @RequestBody ProdutoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<ProdutoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ProdutoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
