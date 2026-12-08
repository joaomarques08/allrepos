package com.estudo.eventos.controller;

import com.estudo.eventos.dto.*;
import com.estudo.eventos.service.*;
import com.estudo.eventos.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {
    private final EventoService service;
    public EventoController(EventoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventoResponse cadastrar(@Valid @RequestBody EventoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<EventoResponse> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public EventoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
}
