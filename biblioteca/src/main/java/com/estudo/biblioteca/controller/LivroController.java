package com.estudo.biblioteca.controller;

import com.estudo.biblioteca.dto.*;
import com.estudo.biblioteca.service.*;
import com.estudo.biblioteca.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final LivroService service;
    public LivroController(LivroService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivroResponse cadastrar(@Valid @RequestBody LivroRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<LivroResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public LivroResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
