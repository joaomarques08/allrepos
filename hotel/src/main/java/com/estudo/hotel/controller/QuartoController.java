package com.estudo.hotel.controller;

import com.estudo.hotel.dto.*;
import com.estudo.hotel.service.*;
import com.estudo.hotel.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/quartos")
public class QuartoController {
    private final QuartoService service;
    public QuartoController(QuartoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuartoResponse cadastrar(@Valid @RequestBody QuartoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<QuartoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public QuartoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
