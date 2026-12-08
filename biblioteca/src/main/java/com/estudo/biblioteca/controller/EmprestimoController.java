package com.estudo.biblioteca.controller;

import com.estudo.biblioteca.dto.*;
import com.estudo.biblioteca.service.*;
import com.estudo.biblioteca.entity.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {
    private final EmprestimoService service;
    public EmprestimoController(EmprestimoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmprestimoResponse cadastrar(@Valid @RequestBody EmprestimoRequest request) {
        return service.cadastrar(request);
    }
    @GetMapping
    public List<EmprestimoResponse> listar(
            @RequestParam(required = false) Long livroId,
            @RequestParam(required = false) StatusEmprestimo status) {
        return service.listar(livroId, status);
    }
    @GetMapping("/{id}")
    public EmprestimoResponse buscar(@PathVariable Long id) { return service.buscar(id); }

    @PutMapping("/{id}")
    public EmprestimoResponse atualizar(@PathVariable Long id, @Valid @RequestBody EmprestimoRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/devolucao")
    public StatusResponse devolver(@PathVariable Long id) { return service.devolver(id); }

    @PatchMapping("/{id}/cancelamento")
    public StatusResponse cancelar(@PathVariable Long id) { return service.cancelar(id); }
}
